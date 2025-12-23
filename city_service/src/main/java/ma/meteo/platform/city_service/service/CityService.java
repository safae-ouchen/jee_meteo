package ma.meteo.platform.city_service.service;

import lombok.RequiredArgsConstructor;
import ma.meteo.platform.city_service.model.City;
import ma.meteo.platform.city_service.repository.CityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CityService {

    private final CityRepository cityRepository;

    public City addCity(City city) {
        return cityRepository.save(city);
    }

    public List<City> getAllCities() {
        return cityRepository.findAll();
    }

    public City getCityById(Long id) {
        return cityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("City not found with id " + id));
    }
}
