package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class StorageService {
    // Хранение товаров
    private final Map<UUID, Product> products = new ConcurrentHashMap<>();

    // Хранение статей
    private final Map<UUID, Article> articles = new ConcurrentHashMap<>();

    /**
     * Инициализация тестовых данных
     */
    public StorageService() {
        initializeTestData();
    }

    private void initializeTestData() {
        UUID uuid = UUID.randomUUID();
        products.put(uuid, new SimpleProduct(uuid, "Хлеб", 50));

        uuid = UUID.randomUUID();
        products.put(uuid, new DiscountedProduct(uuid, "Сыр", 100, 20));

        uuid = UUID.randomUUID();
        articles.put(uuid, new Article(uuid, "Новости технологий", "Сегодня анонсирована новая технология."));
    }

    /**
     * Получение списка всех товаров
     */
    public Collection<Product> getAllProducts() {
        return products.values();
    }

    /**
     * Получение списка всех статей
     */
    public Collection<Article> getAllArticles() {
        return articles.values();
    }


    /**
     * Возвращает единую коллекцию объектов для поиска
     */
    public List<Searchable> getAllSearchables() {
        List<Searchable> allItems = new ArrayList<>(products.size() + articles.size());
        allItems.addAll(products.values());
        allItems.addAll(articles.values());
        return allItems;
    }
}