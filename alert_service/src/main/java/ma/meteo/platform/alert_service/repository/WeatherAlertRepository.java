package ma.meteo.platform.alert_service.repository;

import ma.meteo.platform.alert_service.model.WeatherAlert;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WeatherAlertRepository extends JpaRepository<WeatherAlert, Long> {
}
