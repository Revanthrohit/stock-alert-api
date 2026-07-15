package org.example.stockalertapi.mapper;

import org.example.stockalertapi.dto.HoldingDTO;
import org.example.stockalertapi.entity.Holding;

public class HoldingMapper {

    public static Holding toEntity(HoldingDTO dto) {

        Holding holding = new Holding();

        holding.setStockName(dto.getStockName());
        holding.setAveragePrice(dto.getAveragePrice());
        holding.setQuantity(dto.getQuantity());

        return holding;
    }

    public static HoldingDTO toDTO(Holding holding) {

        HoldingDTO dto = new HoldingDTO();

        dto.setStockName(holding.getStockName());
        dto.setAveragePrice(holding.getAveragePrice());
        dto.setQuantity(holding.getQuantity());

        return dto;
    }
}