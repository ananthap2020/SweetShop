package com.example.sweetshop.inventory;

import com.example.sweetshop.sweets.Sweet;
import com.example.sweetshop.sweets.SweetRepository;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private final SweetRepository repository;

    public InventoryService(SweetRepository repository) {
        this.repository = repository;
    }

    public Sweet purchase(Long id) {
        Sweet sweet = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sweet not found"));

        if (sweet.getQuantity() <= 0) {
            throw new RuntimeException("Out of stock");
        }

        sweet.setQuantity(sweet.getQuantity() - 1);
        return repository.save(sweet);
    }
}