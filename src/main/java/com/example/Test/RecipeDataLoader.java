package com.example.Test;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class RecipeDataLoader implements CommandLineRunner {

    private final RecipeService recipeService;

    public RecipeDataLoader(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @Override
    public void run(String... args) {
        recipeService.loadRecipesFromJson();
    }
}
