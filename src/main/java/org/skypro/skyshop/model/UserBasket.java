package org.skypro.skyshop.model;

import java.util.List;

public class UserBasket {
    private final List<BasketItem> items;
    private final double totalCost;

    public UserBasket(List<BasketItem> items, double totalCost) {
        this.items = items;
        this.totalCost = totalCost;
    }

    public List<BasketItem> getItems() {
        return items;
    }

    public double getTotalCost() {
        return totalCost;
    }
}