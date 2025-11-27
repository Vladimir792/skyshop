package org.skypro.skyshop.service;

import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Optional;

@Service
public class StorageService {
    // Хранилище продуктов (ключ - уникальный идентификатор продукта)
    private final Map<UUID, Product> products = new ConcurrentHashMap<>();

    public StorageService() {
        // Тестовая инициализация данных
        UUID product1Id = UUID.fromString("123e4567-e89b-12d3-a456-426655440000");
        products.put(product1Id, new SimpleProduct(product1Id, "Apple iPhone 13 Pro Max", 120_000));

        UUID product2Id = UUID.fromString("aabbccdd-eeff-4444-aaaa-bbbbccccdddd");
        products.put(product2Id, new SimpleProduct(product2Id, "Samsung Galaxy S22 Ultra", 100_000));
    }

    // Методы для взаимодействия с хранилищем ...

    // Метод получения продукта по его идентификатору
    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }

    // Получаем все продукты
    public Iterable<Product> getAllProducts() {
        return products.values();
    }

    // Добавляет продукт в хранилище
    public void addProduct(Product product) {
        products.put(product.getId(), product);
    }

    // Удаляет продукт по его идентификатору
    public boolean removeProduct(UUID id) {
        return products.remove(id) != null;
    }
}