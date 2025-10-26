package com.example.billing;

import com.example.billing.service.BillingService;
import com.example.billing.service.MainMenu;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class BillingApplication implements CommandLineRunner {

    private final MainMenu mainMenu;
    private final BillingService billingService;

    public BillingApplication(MainMenu mainMenu, BillingService billingService) {
        this.mainMenu = mainMenu;
        this.billingService = billingService;
    }

    public static void main(String[] args) {
        SpringApplication.run(BillingApplication.class, args);
    }

    @Override
    public void run(String... args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== Welcome to Billing App ===");

            boolean finished = false;
            while (!finished) {
                System.out.println();
                System.out.println("Select Category:");
                System.out.println("1. Breakfast");
                System.out.println("2. Lunch");
                System.out.println("3. Beverages");
                System.out.print("Enter choice (1-3): ");

                String line = scanner.nextLine().trim();
                int catChoice;
                try {
                    catChoice = Integer.parseInt(line);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter 1, 2 or 3.");
                    continue;
                }

                var menu = mainMenu.getMenu(catChoice);
                if (menu == null) {
                    System.out.println("Invalid category. Try again.");
                    continue;
                }

                boolean orderPlaced = menu.showMenu(scanner, billingService);
                if (orderPlaced) {
                    System.out.println();
                    System.out.println("******** FINAL BILL ********");
                    System.out.println("Total Amount: ₹" + billingService.getTotal());
                    System.out.println("Thank you!");
                    finished = true;
                }
            }
        }
    }
}
