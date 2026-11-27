package com.example.food;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/foods")
@CrossOrigin(origins = "${app.cors-origins:http://localhost:3000}")
public class FoodController {
    private final FoodRepository repo;

    public FoodController(FoodRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Food> list(@RequestParam(required = false) String search) {
        return (search == null || search.isBlank())
                ? repo.findAll()
                : repo.findByNameContainingIgnoreCase(search.trim());
    }
}
