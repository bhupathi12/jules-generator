package com.recipeapp;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {

    public String generateRecipe(List<String> ingredients) {
        if (ingredients.contains("tomatoes") && ingredients.contains("pasta") && ingredients.contains("cheese")) {
            return "Spaghetti with Tomato Sauce: Boil pasta. While pasta is cooking, heat tomatoes and melt cheese. Combine and serve.";
        } else if (ingredients.contains("chicken") && ingredients.contains("rice") && ingredients.contains("curry")) {
            return "Chicken Curry: Cook chicken with curry powder. Serve over a bed of rice.";
        } else {
            return "Stir-fry: Chop all ingredients and stir-fry them in a pan with soy sauce.";
        }
    }
}
