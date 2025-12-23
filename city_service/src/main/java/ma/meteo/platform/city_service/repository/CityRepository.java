package ma.meteo.platform.city_service.repository;

import ma.meteo.platform.city_service.model.City;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CityRepository extends JpaRepository<City, Long> {
}
