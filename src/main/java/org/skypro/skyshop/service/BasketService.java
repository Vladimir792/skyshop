package org.skypro.skyshop.service;

import org.skypro.skyshop.model.BasketItem;
import org.skypro.skyshop.model.UserBasket;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.product.Product;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BasketService {
    private final ProductBasket basket;
    private final StorageService storageService;

    public BasketService(ProductBasket basket, StorageService storageService) {
        this.basket = basket;
        this.storageService = storageService;
    }

    public void addToBasket(UUID id) {
        Product product = storageService.getProductById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product with ID " + id + " not found."));
        basket.addProduct(id);
    }

    public UserBasket getUserBasket() {
        Map<UUID, Integer> cartContents = basket.getAllProducts();
        List<BasketItem> items = new ArrayList<>();
        double totalCost = 0.0;
        for (Map.Entry<UUID, Integer> entry : cartContents.entrySet()) {
            Product product = storageService.getProductById(entry.getKey())
                    .orElseThrow(IllegalStateException::new);
            BasketItem basketItem = new BasketItem(product, entry.getValue());
            items.add(basketItem);
            totalCost += product.getPrice() * entry.getValue();
        }
        return new UserBasket(items, totalCost);
    }
}