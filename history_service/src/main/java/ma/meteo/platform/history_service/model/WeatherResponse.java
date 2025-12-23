package ma.meteo.platform.history_service.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeatherResponse {

    private String city;
    private double temperature;
    private double humidity;
    private double windSpeed;
    private String description;
    private String timestamp;
}
