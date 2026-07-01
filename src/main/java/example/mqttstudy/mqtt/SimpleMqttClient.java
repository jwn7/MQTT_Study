package example.mqttstudy.mqtt;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

import example.mqttstudy.service.SensorDataService;
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class SimpleMqttClient {

    private final SensorDataService sensorDataService;

    public SimpleMqttClient(SensorDataService sensorDataService) {
        this.sensorDataService = sensorDataService;
    }

    @Value("${mqtt.broker-url}")
    private String brokerUrl;

    @Value("${mqtt.username}")
    private String username;

    @Value("${mqtt.password}")
    private String password;

    @Value("${mqtt.client-id}")
    private String clientId;

    @Value("${mqtt.topic}")
    private String topic;

    private MqttClient client;

    @PostConstruct
    public void init() throws MqttException {
        connect();
        subscribe(topic);
    }

    public void connect() throws MqttException {
        client = new MqttClient(brokerUrl, clientId, new MemoryPersistence());

        client.setCallback(new MqttCallback() {
            @Override
            public void connectionLost(Throwable cause) {
                System.out.println("MQTT 연결 끊김: " + cause.getMessage());
            }

            @Override
            public void messageArrived(String topic, MqttMessage message) {
                byte[] rawPayload = message.getPayload();
                String payload = new String(rawPayload, StandardCharsets.UTF_8);

                System.out.println("MQTT 수신 topic = " + topic);
                System.out.println("MQTT raw payload bytes = " + Arrays.toString(rawPayload));
                System.out.println("MQTT raw payload length = " + rawPayload.length);
                System.out.println("MQTT 수신 payload = " + payload);

                try {
                    sensorDataService.saveGpsPayload(payload);
                } catch (Exception e) {
                    System.out.println("DB 저장 실패");
                    e.printStackTrace();
                }
            }

            @Override
            public void deliveryComplete(IMqttDeliveryToken token) {
                System.out.println("MQTT 발행 완료");
            }
        });

        MqttConnectOptions options = new MqttConnectOptions();
        options.setServerURIs(new String[]{brokerUrl});
        options.setUserName(username);
        options.setPassword(password.toCharArray());
        options.setCleanSession(true);

        client.connect(options);

        System.out.println("MQTT 연결 성공: " + brokerUrl);
    }

    public void subscribe(String topic) throws MqttException {
        client.subscribe(topic, 1);

        System.out.println("MQTT 구독 시작: " + topic);
    }

    public void publish(String topic, String payload) throws MqttException {
        MqttMessage message = new MqttMessage(payload.getBytes(StandardCharsets.UTF_8));
        message.setQos(1);
        message.setRetained(false);

        client.publish(topic, message);

        System.out.println("MQTT 발행 topic = " + topic);
        System.out.println("MQTT 발행 payload = " + payload);
    }

    @PreDestroy
    public void destroy() throws MqttException {
        if(client != null && client.isConnected()) {
            client.disconnect();
            client.close();
        }
    }


}
