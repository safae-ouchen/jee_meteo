package ma.meteo.platform.weather_server.web;

import lombok.RequiredArgsConstructor;
import ma.meteo.platform.weather_server.model.WeatherResponse;
import ma.meteo.platform.weather_server.service.WeatherService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService weatherService;

    // via Gateway : GET /weather-server/weather/Rabat
    @GetMapping("/{city}")
    public WeatherResponse getWeather(@PathVariable String city) {
        return weatherService.getWeather(city);
    }
}
