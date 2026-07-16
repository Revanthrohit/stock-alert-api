package org.example.stockalertapi.dto;

import jakarta.validation.constraints.NotNull;

public class AlertDTO {

    @NotNull
    private Long holdingId;

    @NotNull
    private Boolean alertsEnabled;

    @NotNull
    private Boolean positiveNews;

    @NotNull
    private Boolean negativeNews;

    @NotNull
    private Boolean dividend;

    @NotNull
    private Boolean results;

    public AlertDTO() {
    }

    public Long getHoldingId() {
        return holdingId;
    }

    public void setHoldingId(Long holdingId) {
        this.holdingId = holdingId;
    }

    public Boolean getAlertsEnabled() {
        return alertsEnabled;
    }

    public void setAlertsEnabled(Boolean alertsEnabled) {
        this.alertsEnabled = alertsEnabled;
    }

    public Boolean getPositiveNews() {
        return positiveNews;
    }

    public void setPositiveNews(Boolean positiveNews) {
        this.positiveNews = positiveNews;
    }

    public Boolean getNegativeNews() {
        return negativeNews;
    }

    public void setNegativeNews(Boolean negativeNews) {
        this.negativeNews = negativeNews;
    }

    public Boolean getDividend() {
        return dividend;
    }

    public void setDividend(Boolean dividend) {
        this.dividend = dividend;
    }

    public Boolean getResults() {
        return results;
    }

    public void setResults(Boolean results) {
        this.results = results;
    }
}