package com.example.billing.service;

import com.example.billing.model.Item;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Primary
@Component("breakfastMenu")
public class BreakfastMenu implements MenuService {

    private final List<Item> items = List.of(
            new Item(1, "Poha", 40),
            new Item(2, "Upma", 50)
    );

    @Override
    public String getCategoryName() {
        return "Breakfast";
    }

    @Override
    public List<Item> getItems() {
        return items;
    }

    @Override
    public boolean showMenu(Scanner scanner, BillingService billingService) {
        System.out.println();
        System.out.println("-- " + getCategoryName() + " Menu --");
        items.forEach(i -> System.out.printf("%d. %s - ₹%d%n", i.getId(), i.getName(), i.getPrice()));
        System.out.print("Enter item number: ");

        String line = scanner.nextLine().trim();
        int itemChoice;
        try {
            itemChoice = Integer.parseInt(line);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Returning to main menu.");
            return false;
        }

        if (itemChoice < 1 || itemChoice > items.size()) {
            System.out.println("Invalid item. Returning to main menu.");
            return false;
        }

        Item selected = items.get(itemChoice - 1);

        while (true) {
            System.out.println();
            System.out.println("Selected: " + selected.getName() + " -> ₹" + selected.getPrice());
            System.out.println("1. Order (Finalize)");
            System.out.println("2. Select More (Add & back to main menu)");
            System.out.print("Enter choice (1-2): ");

            String optLine = scanner.nextLine().trim();
            if ("1".equals(optLine)) {
                billingService.add(selected.getPrice());
                System.out.printf("Added: %s -> ₹%d. Current Total: ₹%d%n",
                        selected.getName(), selected.getPrice(), billingService.getTotal());
                return true;
            } else if ("2".equals(optLine)) {
                billingService.add(selected.getPrice());
                System.out.printf("Added: %s -> ₹%d. Current Total: ₹%d%n",
                        selected.getName(), selected.getPrice(), billingService.getTotal());
                return false;
            } else {
                System.out.println("Invalid option. Enter 1 or 2.");
            }
        }
    }
}
