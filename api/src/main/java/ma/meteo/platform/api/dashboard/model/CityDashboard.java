package ma.meteo.platform.api.dashboard.model;

import lombok.Data;

import java.util.List;

@Data
public class CityDashboard {

    private String city;
    private String country;

    private AlertResponse currentAlert;          // météo + alerte actuelle
    private List<WeatherHistory> history;        // historique complet
}
