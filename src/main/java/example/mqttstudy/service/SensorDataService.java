package example.mqttstudy.service;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import example.mqttstudy.dto.SensorDataDto;
import example.mqttstudy.mapper.SensorDataMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SensorDataService {

    private final SensorDataMapper sensorDataMapper;
    private final ObjectMapper objectMapper;

    public SensorDataService(SensorDataMapper sensorDataMapper, ObjectMapper objectMapper) {
        this.sensorDataMapper = sensorDataMapper;
        this.objectMapper = objectMapper;
    }

    public void saveGpsPayload(String payload) throws JsonProcessingException {
        JsonNode root = objectMapper.readTree(payload);

        String uuid = root.get("uuid").asText();
        String datetime = root.get("datetime").asText();

        JsonNode gps = root.get("gps");
        Double lat = gps.get("lat").asDouble();
        Double lng = gps.get("lng").asDouble();
        Integer heartRate = null;
        if (root.has("heartRate") && !root.get("heartRate").isNull()) {
            heartRate = root.get("heartRate").asInt();
        }


        SensorDataDto dto = new SensorDataDto();
        dto.setDuid(uuid);
        dto.setMeasured(LocalDateTime.parse(datetime));
        dto.setType("gps");
        dto.setLat(lat);
        dto.setLng(lng);
        dto.setHeartRate(heartRate);
        dto.setPayload(payload);
        dto.setRegistered(LocalDateTime.now());

        sensorDataMapper.upsertSensorData(dto);

        System.out.println("DB 저장 요청 완료 duid = " + uuid);

    }

}
