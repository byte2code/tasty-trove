package com.example.TastyTrove;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import org.junit.jupiter.api.Test;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

class TastyTroveWorkflowTest {

    @Test
    void suggestsSelectedCuisineAndIngredient() {
        try (ConfigurableApplicationContext context = new SpringApplicationBuilder(TastyTroveApplication.class)
                .web(WebApplicationType.NONE)
                .run()) {
            TastyTroveWorkflow workflow = new TastyTroveWorkflow(
                    context,
                    scannerFor("Bipin", "2", "2")
            );

            String output = ConsoleTestSupport.captureOutput(workflow::run);

            assertTrue(output.contains("Hello user Bipin, here is your suggested dish:"));
            assertTrue(output.contains("You can make Idli using the following ingredients:"));
            assertTrue(output.contains("1. Rice"));
        }
    }

    @Test
    void retriesBlankNameAndInvalidChoices() {
        try (ConfigurableApplicationContext context = new SpringApplicationBuilder(TastyTroveApplication.class)
                .web(WebApplicationType.NONE)
                .run()) {
            TastyTroveWorkflow workflow = new TastyTroveWorkflow(
                    context,
                    scannerFor("", "Bipin", "9", "1", "0", "3")
            );

            String output = ConsoleTestSupport.captureOutput(workflow::run);

            assertTrue(output.contains("Value cannot be blank. Please try again."));
            assertTrue(output.contains("Invalid choice."));
            assertTrue(output.contains("You can make Upma using the following ingredients:"));
        }
    }

    private Scanner scannerFor(String... lines) {
        String input = String.join(System.lineSeparator(), lines) + System.lineSeparator();
        return new Scanner(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
    }
}
