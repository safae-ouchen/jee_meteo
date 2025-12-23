package ma.meteo.platform.alert_service.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WeatherAlert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;
    private String alertType;   // CANICULE / VENT_FORT / HUMIDITE_ELEVEE
    private String message;
    private String timestamp;
}
