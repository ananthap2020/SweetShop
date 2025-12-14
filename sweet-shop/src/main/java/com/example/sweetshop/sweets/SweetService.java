package com.example.sweetshop.sweets;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SweetService {

    private final SweetRepository repository;

    public SweetService(SweetRepository repository) {
        this.repository = repository;
    }

    public Sweet addSweet(Sweet sweet) {
        return repository.save(sweet);
    }

    public List<Sweet> getAll() {
        return repository.findAll();
    }
}