package org.skypro.skyshop.model;

import java.util.List;
import java.util.Objects;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserBasket that = (UserBasket) o;
        return Double.compare(that.totalCost, totalCost) == 0 &&
                Objects.equals(items, that.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(items, totalCost);
    }

    @Override
    public String toString() {
        return "UserBasket{" +
                "items=" + items +
                ", totalCost=" + totalCost +
                '}';
    }
}