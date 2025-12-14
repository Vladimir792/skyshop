package org.skypro.skyshop.service;

import org.skypro.skyshop.exception.NoSuchProductException;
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

    // Хранилище товаров (продуктов)
    private final Map<UUID, Product> products = new ConcurrentHashMap<>();

    // Хранилище статей
    private final Map<UUID, Article> articles = new ConcurrentHashMap<>();

    /**
     * Конструктор класса, запускающий начальную загрузку тестовых данных.
     */
    public StorageService() {
        initializeTestData();
    }

    /**
     * Метод для начальной загрузки тестовых данных.
     */
    private void initializeTestData() {
        // Инициализация товаров
        UUID product1Id = UUID.fromString("123e4567-e89b-12d3-a456-426655440000");
        products.put(product1Id, new SimpleProduct(product1Id, "Apple iPhone 13 Pro Max", 120_000));

        UUID product2Id = UUID.fromString("aabbccdd-eeff-4444-aaaa-bbbbccccdddd");
        products.put(product2Id, new SimpleProduct(product2Id, "Samsung Galaxy S22 Ultra", 100_000));

        UUID breadUuid = UUID.randomUUID();
        products.put(breadUuid, new SimpleProduct(breadUuid, "Хлеб", 50));

        UUID cheeseUuid = UUID.randomUUID();
        products.put(cheeseUuid, new DiscountedProduct(cheeseUuid, "Сыр", 100, 20)); // сыр со скидкой 20%

        // Инициализация статей
        UUID newsTechUuid = UUID.randomUUID();
        articles.put(newsTechUuid, new Article(newsTechUuid, "Новости технологий", "Сегодня анонсирована новая технология."));
    }

    /**
     * Получение товара по уникальному идентификатору.
     *
     * @param id Уникальный идентификатор товара
     * @return Обёртка Optional, содержащая товар или пустое значение, если товар не найден
     */
    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(Optional.ofNullable(products.get(id)).orElseThrow(() -> new NoSuchProductException("Товар с ID " + id + " не найден")));
    }

    /**
     * Получение всех доступных товаров.
     *
     * @return Коллекция всех товаров
     */
    public Collection<Product> getAllProducts() {
        return products.values();
    }

    /**
     * Получение всех доступных статей.
     *
     * @return Коллекция всех статей
     */
    public Collection<Article> getAllArticles() {
        return articles.values();
    }

    /**
     * Добавление нового товара в хранилище.
     *
     * @param product Новый товар
     */
    public void addProduct(Product product) {
        products.put(product.getId(), product);
    }

    /**
     * Удаление товара по его идентификатору.
     *
     * @param id Идентификатор товара
     * @return true, если товар успешно удалён, false в противном случае
     */
    public boolean removeProduct(UUID id) {
        return products.remove(id) != null;
    }

    /**
     * Возвращает объединённую коллекцию всех поисковых объектов (товаров и статей).
     *
     * @return Список Searchable-объектов
     */
    public List<Searchable> getAllSearchables() {
        List<Searchable> searchables = new ArrayList<>(products.size() + articles.size());
        searchables.addAll(products.values()); // добавляем все товары
        searchables.addAll(articles.values()); // добавляем все статьи
        return searchables;
    }
}