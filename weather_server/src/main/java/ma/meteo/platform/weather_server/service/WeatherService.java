package ma.meteo.platform.weather_server.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import ma.meteo.platform.weather_server.feign.HistoryClient;
import ma.meteo.platform.weather_server.model.ExternalWeatherResponse;
import ma.meteo.platform.weather_server.model.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class WeatherService {

    private final HistoryClient historyClient;
    private final RestTemplate restTemplate;

    @Value("${weather.api.base-url}")
    private String baseUrl;

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.units:metric}")
    private String units;

    @Value("${weather.api.lang:fr}")
    private String lang;

    @CircuitBreaker(name = "weatherService", fallbackMethod = "getWeatherFallback")
    public WeatherResponse getWeather(String city) {

        // 1️⃣ Construire l’URL vers OpenWeatherMap
        URI uri = UriComponentsBuilder
                .fromHttpUrl(baseUrl + "/weather")
                .queryParam("q", city)
                .queryParam("appid", apiKey)
                .queryParam("units", units)
                .queryParam("lang", lang)
                .build()
                .toUri();

        // 2️⃣ Appel HTTP externe
        ExternalWeatherResponse apiResp =
                restTemplate.getForObject(uri, ExternalWeatherResponse.class);

        if (apiResp == null || apiResp.getMain() == null) {
            throw new IllegalStateException("Réponse météo invalide pour la ville : " + city);
        }

        // 3️⃣ Mapper vers ton WeatherResponse interne
        WeatherResponse response = new WeatherResponse();
        response.setCity(city);
        response.setTemperature(apiResp.getMain().getTemp());
        response.setHumidity(apiResp.getMain().getHumidity());
        response.setWindSpeed(
                apiResp.getWind() != null ? apiResp.getWind().getSpeed() : 0
        );
        response.setDescription(
                apiResp.getWeather() != null && !apiResp.getWeather().isEmpty()
                        ? apiResp.getWeather().get(0).getDescription()
                        : "N/A"
        );
        response.setTimestamp(Instant.now().toString());

        // 4️⃣ Toujours enregistrer dans HISTORY-SERVICE
        historyClient.saveWeather(response);

        return response;
    }

    // 🔁 Fallback en cas d’erreur API, timeout, etc.
    public WeatherResponse getWeatherFallback(String city, Throwable ex) {
        WeatherResponse degraded = new WeatherResponse();
        degraded.setCity(city);
        degraded.setTemperature(0);
        degraded.setHumidity(0);
        degraded.setWindSpeed(0);
        degraded.setDescription("Service météo dégradé (fallback) : "
                + ex.getClass().getSimpleName());
        degraded.setTimestamp(Instant.now().toString());
        return degraded;
    }
}
