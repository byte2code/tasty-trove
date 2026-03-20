package com.example.TastyTrove;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class Lentils implements Ingredients {
    private String cuisine = "Chinese";

    private final List<String> chineseLentilsRecipes = new ArrayList<String>();
    private final List<String> northIndianLentilsRecipes = new ArrayList<String>();
    private final List<String> southIndianLentilsRecipes = new ArrayList<String>();

    public Lentils() {
	Collections.addAll(chineseLentilsRecipes, "Soy Sauce", "Sesame Oil", "Onion", "Ginger");
	Collections.addAll(northIndianLentilsRecipes, "Spices", "Lentils", "Cooking Oil", "Onions", "Garlic");
	Collections.addAll(southIndianLentilsRecipes, "Turmeric", "Lentils", "Mustard Seed", "Salt");
    }

    @Override
    public void setIngredient(String ingredient) {
        this.cuisine = ingredient;
    }

    @Override
    public String getDishDetail() {
        return switch (cuisine) {
            case "NorthIndian" -> "Curry";
            case "SouthIndian" -> "Sambhar";
            default -> "Bulgogi";
        };
    }

    @Override
    public List<String> getIngredientsDetail() {
        return switch (cuisine) {
            case "NorthIndian" -> northIndianLentilsRecipes;
            case "SouthIndian" -> southIndianLentilsRecipes;
            default -> chineseLentilsRecipes;
        };
    }
}
