package org.skypro.skyshop.model.product;

import java.util.UUID;


public class DiscountedProduct extends Product {
    private final int discountPercentage;  // Процент скидки

    public DiscountedProduct(UUID id, String name, int basePrice, int discountPercentage) {
        super(id, name, calculateDiscountedPrice(basePrice, discountPercentage));
        this.discountPercentage = discountPercentage;
    }

    private static int calculateDiscountedPrice(int basePrice, int discountPercentage) {
        return (int)(basePrice * (1.0 - discountPercentage / 100.0));
    }

    @Override
    public boolean isSpecial() {
        return true;              // Товары со скидкой относятся к специальным товарам
    }

    @Override
    public String toString() {
        return "Товар со скидкой{" +
                "ID=" + getId() +
                ", название='" + getName() + '\'' +
                ", цена=" + getPrice() +
                ", скидка=" + discountPercentage + "%}";
    }
}