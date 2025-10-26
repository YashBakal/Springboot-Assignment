package com.example.billing.service;

import com.example.billing.model.Item;
import java.util.List;
import java.util.Scanner;

public interface MenuService {
    String getCategoryName();
    List<Item> getItems();
    boolean showMenu(Scanner scanner, BillingService billingService);
}
