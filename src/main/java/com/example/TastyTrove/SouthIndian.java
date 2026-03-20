package com.example.TastyTrove;

import org.springframework.stereotype.Component;

@Component("southIndian")
public class SouthIndian extends AbstractRecipe {

    public SouthIndian(Lentils lentils, Rice rice, Wheat wheat) {
        super(lentils, rice, wheat);
    }

    @Override
    protected String getCuisineName() {
        return "SouthIndian";
    }
}
