package ma.meteo.platform.api.dashboard.web;

import lombok.RequiredArgsConstructor;
import ma.meteo.platform.api.dashboard.model.CityDashboard;
import ma.meteo.platform.api.dashboard.service.DashboardService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    // Vue globale : toutes les villes
    @GetMapping
    public Flux<CityDashboard> getDashboard() {
        return dashboardService.getDashboard();
    }

    // Vue d'une seule ville
    @GetMapping("/{city}")
    public Mono<CityDashboard> getDashboardForCity(@PathVariable String city) {
        return dashboardService.getDashboardForCity(city);
    }
}

