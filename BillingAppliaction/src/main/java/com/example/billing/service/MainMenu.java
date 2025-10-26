package com.example.billing.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class MainMenu {

    private final MenuService breakfast;
    private final MenuService lunch;
    private final MenuService beverages;

    public MainMenu(
            @Qualifier("breakfastMenu") MenuService breakfast,
            @Qualifier("lunchMenu") MenuService lunch,
            @Qualifier("beveragesMenu") MenuService beverages) {
        this.breakfast = breakfast;
        this.lunch = lunch;
        this.beverages = beverages;
    }

    public MenuService getMenu(int choice) {
        return switch (choice) {
            case 1 -> breakfast;
            case 2 -> lunch;
            case 3 -> beverages;
            default -> null;
        };
    }
}
