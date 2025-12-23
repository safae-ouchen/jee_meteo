package ma.meteo.platform.city_service.feign;

import ma.meteo.platform.city_service.model.WeatherResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "history-service")
public interface HistoryClient {

    @PostMapping("/history")
    void saveHistory(@RequestBody WeatherResponse weatherResponse);
}
