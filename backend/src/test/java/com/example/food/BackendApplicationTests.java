package com.example.food;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BackendApplicationTests {
    @Autowired FoodController controller;

    @Test
    void searchIsCaseInsensitive() {
        assertEquals(12, controller.list(null).size());
        var hits = controller.list("PHỞ");
        assertEquals(1, hits.size());
        assertEquals(6, hits.get(0).recipeSteps.size());
    }

    @Autowired CommandLineRunner seed;

    @Test
    void seedTwiceDoesNotDuplicate() throws Exception {
        seed.run(); // the app already seeded once at startup
        assertEquals(12, controller.list(null).size());
    }
}
