package org.example.stockalertapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class HoldingDTO {

    @NotBlank(message = "Stock name is required")
    private String stockName;

    @Positive(message = "Average price must be greater than 0")
    private Double averagePrice;

    @Positive(message = "Quantity must be greater than 0")
    private Integer quantity;

    public HoldingDTO() {
    }

    public String getStockName() {
        return stockName;
    }

    public void setStockName(String stockName) {
        this.stockName = stockName;
    }

    public Double getAveragePrice() {
        return averagePrice;
    }

    public void setAveragePrice(Double averagePrice) {
        this.averagePrice = averagePrice;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}