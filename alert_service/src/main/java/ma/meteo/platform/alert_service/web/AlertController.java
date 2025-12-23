package ma.meteo.platform.alert_service.controller;

import lombok.RequiredArgsConstructor;
import ma.meteo.platform.alert_service.model.AlertResponse;
import ma.meteo.platform.alert_service.service.AlertService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/alert")
public class AlertController {

    private final AlertService alertService;

    // Exemple : GET /alert/check?city=Rabat
    @GetMapping("/check")
    public AlertResponse checkAlert(@RequestParam String city) {
        return alertService.checkAlert(city);
    }
}
