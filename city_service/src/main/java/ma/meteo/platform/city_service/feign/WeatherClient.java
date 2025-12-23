package ma.meteo.platform.city_service.feign;

import ma.meteo.platform.city_service.model.WeatherResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "weather-server")
public interface WeatherClient {

    @GetMapping("/weather/{city}")
    WeatherResponse getWeather(@PathVariable("city") String cityName);
}
