package ma.meteo.platform.alert_service.service;

import lombok.RequiredArgsConstructor;
import ma.meteo.platform.alert_service.feign.WeatherClient;
import ma.meteo.platform.alert_service.model.AlertResponse;
import ma.meteo.platform.alert_service.model.WeatherResponse;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AlertService {

    private final WeatherClient weatherClient;

    public AlertResponse checkAlert(String city) {
        // 1️⃣ Récupérer la météo depuis weather-server via Feign
        WeatherResponse weather = weatherClient.getWeather(city);

        // 2️⃣ Déterminer le message d’alerte
        String alertMessage = buildAlertMessage(weather);

        // 3️⃣ Construire la réponse
        return new AlertResponse(
                weather.getCity(),
                weather.getTemperature(),
                weather.getHumidity(),
                weather.getWindSpeed(),
                weather.getDescription(),
                alertMessage,
                weather.getTimestamp()
        );
    }

    private String buildAlertMessage(WeatherResponse w) {

        // Exemple de règles simples :
        if (w.getTemperature() > 40) {
            return "🔥 Alerte canicule !";
        }

        if (w.getTemperature() < 5) {
            return "❄️ Alerte froid extrême !";
        }

        if (w.getWindSpeed() > 30) {
            return "💨 Alerte vent fort !";
        }

        if (w.getHumidity() > 80) {
            return "💧 Humidité élevée !";
        }

        return "✔️ Pas d’alerte particulière.";
    }
}
