package com.example.TastyTrove;

public interface Recipe {

    void getDetails();

    void setUserName(String userName);

    void setIngredients(String ingredient); // This method is responsible for setting the ingredient attribute based on
					     // Dependency Injection.
    						// Accepts recipe/cuisine name

}
