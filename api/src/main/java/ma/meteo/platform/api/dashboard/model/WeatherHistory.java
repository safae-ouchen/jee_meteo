package ma.meteo.platform.api.dashboard.model;

import lombok.Data;

@Data
public class WeatherHistory {

    private Long id;
    private String city;
    private double temperature;
    private double humidity;
    private double windSpeed;
    private String description;
    private String weatherTimestamp;
    private String savedAt;
}
