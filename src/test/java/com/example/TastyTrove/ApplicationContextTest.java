package com.example.TastyTrove;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

class ApplicationContextTest {

    @Test
    void loadsAllRecipeAndIngredientBeans() {
        try (ConfigurableApplicationContext context = new SpringApplicationBuilder(TastyTroveApplication.class)
                .web(WebApplicationType.NONE)
                .run()) {
            assertNotNull(context.getBean("northIndian", Recipe.class));
            assertNotNull(context.getBean("southIndian", Recipe.class));
            assertNotNull(context.getBean("chinese", Recipe.class));
            assertNotNull(context.getBean("lentils", Ingredients.class));
            assertNotNull(context.getBean("rice", Ingredients.class));
            assertNotNull(context.getBean("wheat", Ingredients.class));
        }
    }
}
