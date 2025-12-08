package org.skypro.skyshop.model.product;

import org.skypro.skyshop.model.search.Searchable;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.Objects;
import java.util.UUID;

public abstract class Product implements Searchable {
    private final UUID id;
    private final String name;
    private final int price;

    protected Product(UUID id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public abstract boolean isSpecial(); // Абстрактный метод, реализация зависит от подкласса

    @JsonIgnore
    @Override
    public String getSearchTerm() {
        return name; // Вернем имя товара для поисковых целей
    }

    @JsonIgnore
    @Override
    public String getContentType() {
        return "PRODUCT"; // Тип сущности - PRODUCT
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return id.equals(product.id); // Равенство определяется уникальным ID
    }

    @Override
    public int hashCode() {
        return Objects.hash(id); // Хэш-код вычисляется по полю id
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}