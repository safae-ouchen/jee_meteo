package ma.meteo.platform.api.dashboard.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.meteo.platform.api.dashboard.model.AlertResponse;
import ma.meteo.platform.api.dashboard.model.City;
import ma.meteo.platform.api.dashboard.model.CityDashboard;
import ma.meteo.platform.api.dashboard.model.WeatherHistory;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class DashboardService {

    private final WebClient.Builder webClientBuilder; // 👈 injecté depuis WebClientConfig

    public Flux<CityDashboard> getDashboard() {
        WebClient client = webClientBuilder.build();

        // 1️⃣ récupérer les villes depuis city-service
        return client.get()
                .uri("http://city-service/cities")
                .retrieve()
                .bodyToFlux(City.class)
                .flatMap(city -> buildCityDashboard(client, city));
    }

    public Mono<CityDashboard> getDashboardForCity(String cityName) {
        WebClient client = webClientBuilder.build();

        return client.get()
                .uri("http://city-service/cities")
                .retrieve()
                .bodyToFlux(City.class)
                .filter(c -> c.getName() != null &&
                        c.getName().equalsIgnoreCase(cityName))
                .singleOrEmpty()
                .switchIfEmpty(Mono.error(new RuntimeException("City not found: " + cityName)))
                .flatMap(city -> buildCityDashboard(client, city));
    }

    private Mono<CityDashboard> buildCityDashboard(WebClient client, City city) {

        // ---- 1️⃣ Alerte + météo actuelle
        Mono<AlertResponse> alertMono = client.get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("http")
                        .host("alert-service")
                        .path("/alert/check")
                        .queryParam("city", city.getName())
                        .build())
                .retrieve()
                .bodyToMono(AlertResponse.class)
                .onErrorResume(ex -> {
                    if (ex instanceof WebClientResponseException we) {
                        log.error("[Dashboard] Erreur HTTP alert-service pour {} : status={}, body={}",
                                city.getName(), we.getStatusCode(), we.getResponseBodyAsString());
                    } else {
                        log.error("[Dashboard] Erreur générale alert-service pour {}", city.getName(), ex);
                    }
                    // 👇 pas d'alerte → on renverra un objet vide plus tard
                    return Mono.empty();
                });

        // ---- 2️⃣ Historique complet
        Flux<WeatherHistory> historyFlux = client.get()
                .uri("http://history-service/history/city/{city}", city.getName())
                .retrieve()
                .bodyToFlux(WeatherHistory.class)
                .onErrorResume(ex -> {
                    if (ex instanceof WebClientResponseException we) {
                        log.error("[Dashboard] Erreur HTTP history-service pour {} : status={}, body={}",
                                city.getName(), we.getStatusCode(), we.getResponseBodyAsString());
                    } else {
                        log.error("[Dashboard] Erreur générale history-service pour {}", city.getName(), ex);
                    }
                    return Flux.empty(); // pas d'historique plutôt que 500
                });

        // ---- 3️⃣ assembler alerte + historique
        return Mono.zip(
                        // ❌ PLUS de defaultIfEmpty(null)
                        // ✅ on fournit un objet non nul par défaut
                        alertMono.switchIfEmpty(Mono.just(new AlertResponse())),
                        historyFlux.collectList()
                )
                .map(tuple -> {
                    AlertResponse alert = tuple.getT1();
                    List<WeatherHistory> history = tuple.getT2();

                    CityDashboard dto = new CityDashboard();
                    dto.setCity(city.getName());
                    dto.setCountry(city.getCountry());
                    dto.setCurrentAlert(alert);   // peut être "vide" mais jamais null côté Reactor
                    dto.setHistory(history);
                    return dto;
                });
    }
}
