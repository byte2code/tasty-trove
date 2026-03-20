package com.example.TastyTrove;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class Rice implements Ingredients {
    private String cuisine = "Chinese";

    private final List<String> chineseRiceRecipes = new ArrayList<String>();
    private final List<String> northIndianRiceRecipes = new ArrayList<String>();
    private final List<String> southIndianRiceRecipes = new ArrayList<String>();

    public Rice() {
	Collections.addAll(chineseRiceRecipes, "Steamed Rice", "Ginger", "Garlic", "Soy Sauce", "Vinegar");
	Collections.addAll(northIndianRiceRecipes, "Cooking Oil", "Rice", "Onions", "Tomatoes", "salt");
	Collections.addAll(southIndianRiceRecipes, "Rice", "Salt", "Black Gram");
    }

    @Override
    public void setIngredient(String ingredient) {
        this.cuisine = ingredient;
    }

    @Override
    public String getDishDetail() {
        return switch (cuisine) {
            case "NorthIndian" -> "Biryani";
            case "SouthIndian" -> "Idli";
            default -> "Chinese Fried Rice";
        };
    }

    @Override
    public List<String> getIngredientsDetail() {
        return switch (cuisine) {
            case "NorthIndian" -> northIndianRiceRecipes;
            case "SouthIndian" -> southIndianRiceRecipes;
            default -> chineseRiceRecipes;
        };
    }
}
