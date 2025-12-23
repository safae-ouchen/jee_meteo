package ma.meteo.platform.weather_server.feign;

import ma.meteo.platform.weather_server.model.WeatherResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "history-service")
public interface HistoryClient {

    @PostMapping("/history")
    void saveWeather(@RequestBody WeatherResponse response);
}
