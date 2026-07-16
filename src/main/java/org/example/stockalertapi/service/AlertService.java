package org.example.stockalertapi.service;

import org.example.stockalertapi.entity.Alert;
import org.example.stockalertapi.repository.AlertRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlertService {

    private final AlertRepository alertRepository;

    public AlertService(AlertRepository alertRepository) {
        this.alertRepository = alertRepository;
    }

    public Alert saveAlert(Alert alert) {
        return alertRepository.save(alert);
    }

    public List<Alert> getAllAlerts() {
        return alertRepository.findAll();
    }

    public Alert getAlertById(Long id) {
        return alertRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alert not found"));
    }

    public Alert updateAlert(Long id, Alert alert) {

        Alert existingAlert = alertRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alert not found"));

        existingAlert.setHoldingId(alert.getHoldingId());
        existingAlert.setAlertsEnabled(alert.getAlertsEnabled());
        existingAlert.setPositiveNews(alert.getPositiveNews());
        existingAlert.setNegativeNews(alert.getNegativeNews());
        existingAlert.setDividend(alert.getDividend());
        existingAlert.setResults(alert.getResults());

        return alertRepository.save(existingAlert);
    }

    public void deleteAlert(Long id) {

        Alert alert = alertRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alert not found"));

        alertRepository.delete(alert);
    }
}