package org.example.stockalertapi.controller;

import jakarta.validation.Valid;
import org.example.stockalertapi.dto.AlertDTO;
import org.example.stockalertapi.entity.Alert;
import org.example.stockalertapi.mapper.AlertMapper;
import org.example.stockalertapi.service.AlertService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alerts")
public class AlertController {

    private final AlertService alertService;

    public AlertController(AlertService alertService) {
        this.alertService = alertService;
    }

    @PostMapping
    public Alert saveAlert(@Valid @RequestBody AlertDTO alertDTO) {

        Alert alert = AlertMapper.toEntity(alertDTO);

        return alertService.saveAlert(alert);
    }

    @GetMapping
    public List<Alert> getAllAlerts() {
        return alertService.getAllAlerts();
    }

    @GetMapping("/{id}")
    public Alert getAlertById(@PathVariable Long id) {
        return alertService.getAlertById(id);
    }

    @PutMapping("/{id}")
    public Alert updateAlert(@PathVariable Long id,
                             @RequestBody Alert alert) {

        return alertService.updateAlert(id, alert);
    }

    @DeleteMapping("/{id}")
    public String deleteAlert(@PathVariable Long id) {

        alertService.deleteAlert(id);

        return "Alert Deleted Successfully";
    }
}