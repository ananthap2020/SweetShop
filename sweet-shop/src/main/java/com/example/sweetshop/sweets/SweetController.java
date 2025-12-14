package com.example.sweetshop.sweets;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/sweets")
public class SweetController {

    private final SweetService sweetService;

    public SweetController(SweetService sweetService) {
        this.sweetService = sweetService;
    }

    // USER + ADMIN
    @GetMapping
    public List<Sweet> getAllSweets() {
        return sweetService.getAll();
    }

    // ADMIN ONLY
    @PostMapping("/admin")
    public Sweet addSweetAsAdmin(@RequestBody Sweet sweet) {
        return sweetService.addSweet(sweet);
    }
}