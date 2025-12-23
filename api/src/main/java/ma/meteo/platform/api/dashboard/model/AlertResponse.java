package ma.meteo.platform.api.dashboard.model;

import lombok.Data;

@Data
public class AlertResponse {

    private String city;
    private double temperature;
    private double humidity;
    private double windSpeed;
    private String description;
    private String alertMessage;
    private String timestamp;
}
