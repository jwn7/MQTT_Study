package example.mqttstudy.dto;

import java.time.LocalDateTime;

public class SensorDataDto {

    private String duid;
    private LocalDateTime measured;
    private String type;
    private Double lat;
    private Double lng;
    private Integer heartRate;
    private String payload;
    private LocalDateTime registered;


    public String getDuid() {
        return duid;
    }
    public void setDuid(String duid) {
        this.duid = duid;
    }
    public LocalDateTime getMeasured() {
        return measured;
    }
    public void setMeasured(LocalDateTime measured) {
        this.measured = measured;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public Double getLat() {
        return lat;
    }
    public void setLat(Double lat) {
        this.lat = lat;
    }
    public Double getLng() {
        return lng;
    }
    public void setLng(Double lng) {
        this.lng = lng;
    }
    public String getPayload() {
        return payload;
    }
    public void setPayload(String payload) {
        this.payload = payload;
    }
    public LocalDateTime getRegistered() {
        return registered;
    }
    public void setRegistered(LocalDateTime registered) {
        this.registered = registered;
    }
    public Integer getHeartRate() {
        return heartRate;
    }

    public void setHeartRate(Integer heartRate) {
        this.heartRate = heartRate;
    }

}
