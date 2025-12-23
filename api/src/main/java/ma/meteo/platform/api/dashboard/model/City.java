package ma.meteo.platform.api.dashboard.model;

import lombok.Data;

@Data
public class City {
    private Long id;
    private String name;
    private String country;
}
