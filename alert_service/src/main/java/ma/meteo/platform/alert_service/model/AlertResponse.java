package ma.meteo.platform.alert_service.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlertResponse {

    private String city;
    private double temperature;
    private double humidity;
    private double windSpeed;
    private String description;
    private String alertMessage;
    private String timestamp;
}
