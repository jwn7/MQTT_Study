package example.mqttstudy.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import example.mqttstudy.mqtt.SimpleMqttClient;
import example.mqttstudy.service.SensorDataService;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MqttController {

    private final SimpleMqttClient simpleMqttClient;
    private final SensorDataService sensorDataService;

    public MqttController(SimpleMqttClient simpleMqttClient, SensorDataService sensorDataService) {
        this.simpleMqttClient = simpleMqttClient;
        this.sensorDataService = sensorDataService;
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


    @PostMapping("/api/sensor-data/gps")
    public String saveGpsData(@RequestBody String payload) throws JsonProcessingException {
        sensorDataService.saveGpsPayload(payload);
        return "saved";
    }
}
