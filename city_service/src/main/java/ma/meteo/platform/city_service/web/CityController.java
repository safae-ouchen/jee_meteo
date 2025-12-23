package ma.meteo.platform.city_service.web;

import lombok.RequiredArgsConstructor;
import ma.meteo.platform.city_service.feign.HistoryClient;
import ma.meteo.platform.city_service.feign.WeatherClient;
import ma.meteo.platform.city_service.model.City;
import ma.meteo.platform.city_service.model.WeatherResponse;
import ma.meteo.platform.city_service.service.CityService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cities")
@RequiredArgsConstructor
public class CityController {

    private final CityService cityService;
    private final WeatherClient weatherClient;
    private final HistoryClient historyClient;

    @GetMapping
    public List<City> getCities() {
        return cityService.getAllCities();
    }

    @PostMapping
    public City createCity(@RequestBody City city) {
        return cityService.addCity(city);
    }

    @GetMapping("/{id}/weather")
    public WeatherResponse getCityWeather(@PathVariable Long id) {
        City city = cityService.getCityById(id);

        // 1) Appel du microservice météo
        WeatherResponse weather = weatherClient.getWeather(city.getName());

        // 2) Enregistrement dans l’historique
        historyClient.saveHistory(weather);

        // 3) Retourne la météo au client
        return weather;
    }
}
