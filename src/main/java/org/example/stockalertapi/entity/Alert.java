package org.example.stockalertapi.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "alerts")
public class Alert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long holdingId;

    private Boolean alertsEnabled;

    private Boolean positiveNews;

    private Boolean negativeNews;

    private Boolean dividend;

    private Boolean results;

    public Alert() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getHoldingId() { return holdingId; }
    public void setHoldingId(Long holdingId) { this.holdingId = holdingId; }

    public Boolean getAlertsEnabled() { return alertsEnabled; }
    public void setAlertsEnabled(Boolean alertsEnabled) { this.alertsEnabled = alertsEnabled; }

    public Boolean getPositiveNews() { return positiveNews; }
    public void setPositiveNews(Boolean positiveNews) { this.positiveNews = positiveNews; }

    public Boolean getNegativeNews() { return negativeNews; }
    public void setNegativeNews(Boolean negativeNews) { this.negativeNews = negativeNews; }

    public Boolean getDividend() { return dividend; }
    public void setDividend(Boolean dividend) { this.dividend = dividend; }

    public Boolean getResults() { return results; }
    public void setResults(Boolean results) { this.results = results; }
}