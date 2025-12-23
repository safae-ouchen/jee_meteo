package ma.meteo.platform.history_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeatherHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;
    private double temperature;
    private double humidity;
    private double windSpeed;
    private String description;

    // timestamp reçu du service météo (sous forme de String)
    private String weatherTimestamp;

    // date/heure d’enregistrement dans l’historique (simple String aussi)
    private String savedAt;
}
