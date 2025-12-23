package ma.meteo.platform.weather_server.model;

import lombok.Data;

import java.util.List;

@Data
public class ExternalWeatherResponse {

    private Main main;
    private Wind wind;
    private List<Weather> weather;

    @Data
    public static class Main {
        private double temp;
        private double humidity;
    }

    @Data
    public static class Wind {
        private double speed;
    }

    @Data
    public static class Weather {
        private String description;
    }
}
