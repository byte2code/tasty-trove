package com.example.TastyTrove;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class IngredientsTest {

    @Test
    void returnsNorthIndianRiceSuggestion() {
        Rice rice = new Rice();
        rice.setIngredient("NorthIndian");

        assertEquals("Biryani", rice.getDishDetail());
        assertTrue(rice.getIngredientsDetail().contains("Rice"));
    }

    @Test
    void returnsSouthIndianWheatSuggestion() {
        Wheat wheat = new Wheat();
        wheat.setIngredient("SouthIndian");

        assertEquals("Pongal", wheat.getDishDetail());
        assertTrue(wheat.getIngredientsDetail().contains("Moong Dal"));
    }
}
