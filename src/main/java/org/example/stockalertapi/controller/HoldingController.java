package org.example.stockalertapi.controller;

import org.example.stockalertapi.entity.Holding;
import org.example.stockalertapi.service.HoldingService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.example.stockalertapi.dto.HoldingDTO;
import org.example.stockalertapi.mapper.HoldingMapper;
import java.util.List;

@RestController
@RequestMapping("/holdings")
public class HoldingController {

    private final HoldingService holdingService;

    public HoldingController(HoldingService holdingService) {
        this.holdingService = holdingService;
    }

    @PostMapping
    public Holding saveHolding(@Valid @RequestBody HoldingDTO holdingDTO) {

        Holding holding = HoldingMapper.toEntity(holdingDTO);

        return holdingService.saveHolding(holding);
    }

    @GetMapping
    public List<Holding> getAllHoldings() {
        return holdingService.getAllHoldings();
    }
    @GetMapping("/{id}")
    public Holding getHoldingById(@PathVariable Long id) {
        return holdingService.getHoldingById(id);
    }

    @PutMapping("/{id}")
    public Holding updateHolding(@PathVariable Long id,
                                 @RequestBody Holding holding) {

        return holdingService.updateHolding(id, holding);
    }

    @DeleteMapping("/{id}")
    public String deleteHolding(@PathVariable Long id) {

        holdingService.deleteHolding(id);

        return "Holding Deleted Successfully";
    }

}