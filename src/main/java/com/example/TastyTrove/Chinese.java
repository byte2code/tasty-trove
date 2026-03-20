package com.example.TastyTrove;

import org.springframework.stereotype.Component;

@Component("chinese")
public class Chinese extends AbstractRecipe {

    public Chinese(Lentils lentils, Rice rice, Wheat wheat) {
        super(lentils, rice, wheat);
    }

    @Override
    protected String getCuisineName() {
        return "Chinese";
    }
}
