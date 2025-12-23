package ma.meteo.platform.history_service.service;

import lombok.RequiredArgsConstructor;
import ma.meteo.platform.history_service.model.WeatherHistory;
import ma.meteo.platform.history_service.model.WeatherResponse;
import ma.meteo.platform.history_service.repository.WeatherHistoryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WeatherHistoryService {

    private final WeatherHistoryRepository repository;

    public WeatherHistory saveFromWeatherResponse(WeatherResponse response) {
        WeatherHistory history = new WeatherHistory();
        history.setCity(response.getCity());
        history.setTemperature(response.getTemperature());
        history.setHumidity(response.getHumidity());
        history.setWindSpeed(response.getWindSpeed());
        history.setDescription(response.getDescription());
        history.setWeatherTimestamp(response.getTimestamp());

        String savedAt = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        history.setSavedAt(savedAt);

        return repository.save(history);
    }

    public List<WeatherHistory> getAll() {
        return repository.findAll();
    }

    public List<WeatherHistory> getByCity(String city) {
        return repository.findByCity(city);
    }
}
