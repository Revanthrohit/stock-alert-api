package org.example.stockalertapi.service;

import org.example.stockalertapi.entity.Holding;
import org.example.stockalertapi.repository.HoldingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HoldingService {

    private final HoldingRepository holdingRepository;

    public HoldingService(HoldingRepository holdingRepository) {
        this.holdingRepository = holdingRepository;
    }

    public Holding saveHolding(Holding holding) {
        return holdingRepository.save(holding);
    }

    public List<Holding> getAllHoldings() {
        return holdingRepository.findAll();
    }
    // Get the holdings by id
    public Holding getHoldingById(Long id) {

        return holdingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Holding not found"));

    }
    // update your holdings
    public Holding updateHolding(Long id, Holding holding) {

        Holding existingHolding = holdingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Holding not found"));



        throw new RuntimeException("Holding not found");
    }

    public void deleteHolding(Long id) {
        holdingRepository.deleteById(id);
    }

}
