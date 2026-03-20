package com.example.TastyTrove;

import java.util.Scanner;
import org.springframework.context.ApplicationContext;

public class TastyTroveWorkflow {

    private final ApplicationContext context;
    private final Scanner scanner;

    public TastyTroveWorkflow(ApplicationContext context, Scanner scanner) {
        this.context = context;
        this.scanner = scanner;
    }

    public void run() {
        System.out.println("Welcome to Tasty Trove Application");
        String userName = promptForNonBlank("Enter your name?");
        Recipe recipe = context.getBean(getRecipeBeanName(), Recipe.class);
        recipe.setUserName(userName);
        recipe.setIngredients(getIngredientType());
        recipe.getDetails();
    }

    private String getRecipeBeanName() {
        Integer choice = promptForMenuChoice(
                "Select Recipe:",
                "1. North Indian",
                "2. South Indian",
                "3. Chinese"
        );

        return switch (choice) {
            case 1 -> "northIndian";
            case 2 -> "southIndian";
            case 3 -> "chinese";
            default -> throw new IllegalStateException("Unexpected recipe choice: " + choice);
        };
    }

    private String getIngredientType() {
        Integer choice = promptForMenuChoice(
                "Select Ingredient:",
                "1. Lentils",
                "2. Rice",
                "3. Wheat"
        );

        return switch (choice) {
            case 1 -> "lentils";
            case 2 -> "rice";
            case 3 -> "wheat";
            default -> throw new IllegalStateException("Unexpected ingredient choice: " + choice);
        };
    }

    private String promptForNonBlank(String prompt) {
        while (true) {
            System.out.println(prompt);
            String value = readLine();
            if (value != null && !value.isBlank()) {
                return value;
            }

            System.out.println("Value cannot be blank. Please try again.");
        }
    }

    private Integer promptForMenuChoice(String prompt, String... options) {
        while (true) {
            System.out.println(prompt);
            for (String option : options) {
                System.out.println(option);
            }

            Integer value = parseInteger(readLine());
            if (value != null && value >= 1 && value <= options.length) {
                return value;
            }

            System.out.println("Invalid choice.");
        }
    }

    private String readLine() {
        if (!scanner.hasNextLine()) {
            return null;
        }

        return scanner.nextLine().trim();
    }

    private Integer parseInteger(String input) {
        if (input == null || input.isBlank()) {
            return null;
        }

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException exception) {
            return null;
        }
    }
}
