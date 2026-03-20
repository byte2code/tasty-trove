package com.example.TastyTrove;

import java.util.Scanner;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class TastyTroveApplication {

    public static void main(String[] args) {
        try (
                ConfigurableApplicationContext context = new SpringApplicationBuilder(TastyTroveApplication.class)
                        .web(WebApplicationType.NONE)
                        .run(args);
                Scanner scanner = new Scanner(System.in)
        ) {
            new TastyTroveWorkflow(context, scanner).run();
        }
    }
}
