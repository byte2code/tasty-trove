package com.example.TastyTrove;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Component;

@Component("wheat")
public class Wheat implements Ingredients {
    private String cuisine = "Chinese";

    private final List<String> chineseWheatRecipe = new ArrayList<String>();
    private final List<String> northIndianWheatRecipe = new ArrayList<String>();
    private final List<String> southIndianWheatRecipe = new ArrayList<String>();

    public Wheat() {
        Collections.addAll(chineseWheatRecipe, "Wheat", "Water", "Sugar", "Yeast", "salt");
        Collections.addAll(northIndianWheatRecipe, "Onions", "Green Chillies", "Water", "Chana Dal");
        Collections.addAll(southIndianWheatRecipe, "Wheat", "Moong Dal", "Water", "salt");
    }

    @Override
    public void setIngredient(String ingredient) {
        this.cuisine = ingredient;
    }

    @Override
    public String getDishDetail() {
        return switch (cuisine) {
            case "NorthIndian" -> "Upma";
            case "SouthIndian" -> "Pongal";
            default -> "Wheat Buns";
        };
    }
    @Override
    public List<String> getIngredientsDetail(){
        return switch (cuisine) {
            case "NorthIndian" -> northIndianWheatRecipe;
            case "SouthIndian" -> southIndianWheatRecipe;
            default -> chineseWheatRecipe;
        };
    }

}
