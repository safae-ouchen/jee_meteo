package ma.meteo.platform.weather_server.scheduler;

import lombok.extern.slf4j.Slf4j;
import ma.meteo.platform.weather_server.model.WeatherResponse;
import ma.meteo.platform.weather_server.service.WeatherService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component
@Slf4j
public class WeatherScheduler {

    private final WeatherService weatherService;
    private final List<String> cities;
    private final boolean enabled;

    public WeatherScheduler(
            WeatherService weatherService,
            @Value("${weather.scheduler.cities:Rabat}") String citiesProp,
            @Value("${weather.scheduler.enabled:true}") boolean enabled) {

        this.weatherService = weatherService;
        this.enabled = enabled;

        this.cities = Arrays.stream(citiesProp.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }

    // 👇 tâche périodique : toutes les 60s (par défaut)
    @Scheduled(fixedRateString = "${weather.scheduler.rate:60000}")
    public void fetchPeriodicWeather() {
        if (!enabled) return;

        for (String city : cities) {
            WeatherResponse response = weatherService.getWeather(city);
            log.info("[Scheduler] Weather for {} -> {}", city, response);
        }
    }
}
