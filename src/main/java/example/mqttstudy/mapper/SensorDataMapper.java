package example.mqttstudy.mapper;


import example.mqttstudy.dto.SensorDataDto;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SensorDataMapper {

    void upsertSensorData(SensorDataDto dto);
}
