package com.example.food;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Food {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    public String name;
    public String imageUrl;
    public String shortDesc;

    // EAGER + @OrderColumn on both lists: two eager bags would throw MultipleBagFetchException
    @ElementCollection(fetch = FetchType.EAGER)
    @OrderColumn
    public List<String> ingredients = new ArrayList<>();

    @ElementCollection(fetch = FetchType.EAGER)
    @OrderColumn
    @Column(length = 1000)
    public List<String> recipeSteps = new ArrayList<>();

    protected Food() {}

    public Food(String name, String imageUrl, String shortDesc, List<String> ingredients, List<String> recipeSteps) {
        this.name = name;
        this.imageUrl = imageUrl;
        this.shortDesc = shortDesc;
        this.ingredients = new ArrayList<>(ingredients);
        this.recipeSteps = new ArrayList<>(recipeSteps);
    }
}
