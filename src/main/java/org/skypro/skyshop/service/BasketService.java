package org.skypro.skyshop.service;

import org.skypro.skyshop.model.BasketItem;
import org.skypro.skyshop.model.UserBasket;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.product.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class BasketService {
    private final ProductBasket basket;
    private final StorageService storageService;

    public BasketService(ProductBasket basket, StorageService storageService) {
        this.basket = basket;
        this.storageService = storageService;
    }

    /**
     * Добавляет товар в корзину по его уникальному идентификатору.
     *
     * @param id Уникальный идентификатор товара
     */
    public void addToBasket(UUID id) {
        Product product = storageService.getProductById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product with ID " + id + " not found."));
        basket.addProduct(id);
    }

    /**
     * Возвращает текущее состояние корзины пользователя.
     *
     * @return Экземпляр {@link UserBasket}, содержащий все товары и сумму заказа
     */
    public UserBasket getUserBasket() {
        Map<UUID, Integer> cartContents = basket.getAllProducts();
        List<BasketItem> items = new ArrayList<>();
        double totalCost = 0.0;

        for (Map.Entry<UUID, Integer> entry : cartContents.entrySet()) {
            Product product = storageService.getProductById(entry.getKey())
                    .orElseThrow(() -> new IllegalStateException("Product with ID " + entry.getKey() + " cannot be loaded from the database."));

            BasketItem basketItem = new BasketItem(product, entry.getValue());
            items.add(basketItem);
            totalCost += product.getPrice() * entry.getValue();
        }

        return new UserBasket(items, totalCost);
    }
}