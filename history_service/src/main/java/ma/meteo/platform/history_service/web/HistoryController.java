package ma.meteo.platform.history_service.web;

import lombok.RequiredArgsConstructor;
import ma.meteo.platform.history_service.model.WeatherHistory;
import ma.meteo.platform.history_service.model.WeatherResponse;
import ma.meteo.platform.history_service.service.WeatherHistoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/history")
@RequiredArgsConstructor
public class HistoryController {

    private final WeatherHistoryService weatherHistoryService;

    // appelé par city_service pour enregistrer une météo
    @PostMapping
    public WeatherHistory saveHistory(@RequestBody WeatherResponse response) {
        return weatherHistoryService.saveFromWeatherResponse(response);
    }

    // récupérer tout l’historique
    @GetMapping
    public List<WeatherHistory> getAll() {
        return weatherHistoryService.getAll();
    }

    // récupérer l’historique pour une ville donnée
    @GetMapping("/city/{city}")
    public List<WeatherHistory> getByCity(@PathVariable String city) {
        return weatherHistoryService.getByCity(city);
    }
}
