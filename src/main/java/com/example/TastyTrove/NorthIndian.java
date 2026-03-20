package com.example.TastyTrove;

import org.springframework.stereotype.Component;

@Component("northIndian")
public class NorthIndian extends AbstractRecipe {

    public NorthIndian(Lentils lentils, Rice rice, Wheat wheat) {
        super(lentils, rice, wheat);
    }

    @Override
    protected String getCuisineName() {
        return "NorthIndian";
    }
}
