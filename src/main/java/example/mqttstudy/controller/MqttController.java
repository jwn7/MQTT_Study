package example.mqttstudy.controller;

import example.mqttstudy.mqtt.SimpleMqttClient;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MqttController {

    private final SimpleMqttClient simpleMqttClient;
    public MqttController(SimpleMqttClient simpleMqttClient) {
        this.simpleMqttClient = simpleMqttClient;
    }

    @PostMapping("/mqtt/publish")
    public String publish(
            @RequestParam(defaultValue = "wbms/test001") String topic,
            @RequestBody String payload
    ) throws MqttException {
        simpleMqttClient.publish(topic, payload);
        return "published";
    }

    @PostMapping("/mqtt/subscribe")
    public String subscribe(
            @RequestParam(defaultValue = "wbms/+") String topic)
        throws MqttException {
        simpleMqttClient.subscribe(topic);
        return "subscribed " + topic;
        }
}
