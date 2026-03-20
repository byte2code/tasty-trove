package com.example.TastyTrove;

import java.util.List;

public interface Ingredients {

    void setIngredient(String ingredient);	// e.g., "Chinese", "NorthIndian"

    String getDishDetail();

    List<String> getIngredientsDetail();
}
