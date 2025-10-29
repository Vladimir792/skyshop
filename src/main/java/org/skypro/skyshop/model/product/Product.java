package org.skypro.skyshop.model.product;

import org.skypro.skyshop.model.search.Searchable;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.Objects;
import java.util.UUID;

public abstract class Product implements Searchable {
    private final UUID id;          // Идентификатор продукта
    private final String name;      // Название товара
    private final int price;        // Цена товара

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

    public abstract boolean isSpecial();  // Признак специального товара

    @JsonIgnore
    @Override
    public String getSearchTerm() {
        return name;                  // Поиск осуществляется по имени товара
    }

    @JsonIgnore
    @Override
    public String getContentType() {
        return "PRODUCT";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Product that)) return false;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Товар{" +
                "ID=" + id +
                ", название='" + name + '\'' +
                ", цена=" + price +
                '}';
    }
}