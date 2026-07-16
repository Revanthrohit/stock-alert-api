package org.example.stockalertapi.mapper;

import org.example.stockalertapi.dto.AlertDTO;
import org.example.stockalertapi.entity.Alert;


public class AlertMapper {

    public static Alert toEntity(AlertDTO dto) {

        Alert alert = new Alert();

        alert.setHoldingId(dto.getHoldingId());
        alert.setAlertsEnabled(dto.getAlertsEnabled());
        alert.setPositiveNews(dto.getPositiveNews());
        alert.setNegativeNews(dto.getNegativeNews());
        alert.setDividend(dto.getDividend());
        alert.setResults(dto.getResults());

        return alert;
    }

    public static AlertDTO toDTO(Alert alert) {

        AlertDTO dto = new AlertDTO();

        dto.setHoldingId(alert.getHoldingId());
        dto.setAlertsEnabled(alert.getAlertsEnabled());
        dto.setPositiveNews(alert.getPositiveNews());
        dto.setNegativeNews(alert.getNegativeNews());
        dto.setDividend(alert.getDividend());
        dto.setResults(alert.getResults());

        return dto;
    }
}