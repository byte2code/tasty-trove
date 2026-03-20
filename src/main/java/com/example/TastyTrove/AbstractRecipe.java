package com.example.TastyTrove;

import java.util.List;

abstract class AbstractRecipe implements Recipe {

    private final Ingredients lentils;
    private final Ingredients rice;
    private final Ingredients wheat;
    private String userName;
    private Ingredients selectedIngredient;

    protected AbstractRecipe(Ingredients lentils, Ingredients rice, Ingredients wheat) {
        this.lentils = lentils;
        this.rice = rice;
        this.wheat = wheat;
    }

    protected abstract String getCuisineName();

    @Override
    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Override
    public void setIngredients(String ingredientType) {
        selectedIngredient = switch (ingredientType.toLowerCase()) {
            case "lentils" -> lentils;
            case "rice" -> rice;
            case "wheat" -> wheat;
            default -> null;
        };

        if (selectedIngredient == null) {
            throw new IllegalArgumentException("Unsupported ingredient type: " + ingredientType);
        }

        selectedIngredient.setIngredient(getCuisineName());
    }

    @Override
    public void getDetails() {
        if (selectedIngredient == null) {
            throw new IllegalStateException("Ingredient must be selected before getting recipe details.");
        }

        System.out.println("Hello user " + userName + ", here is your suggested dish:");
        String dishName = selectedIngredient.getDishDetail();
        List<String> ingredientsList = selectedIngredient.getIngredientsDetail();
        System.out.println("You can make " + dishName + " using the following ingredients:");
        for (int i = 0; i < ingredientsList.size(); i++) {
            System.out.println((i + 1) + ". " + ingredientsList.get(i));
        }
    }
}
