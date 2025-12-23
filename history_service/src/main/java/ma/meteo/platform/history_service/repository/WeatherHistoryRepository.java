package ma.meteo.platform.history_service.repository;

import ma.meteo.platform.history_service.model.WeatherHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WeatherHistoryRepository extends JpaRepository<WeatherHistory, Long> {

    List<WeatherHistory> findByCity(String city);
}
