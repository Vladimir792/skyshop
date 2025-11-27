package org.skypro.skyshop.service;

import org.skypro.skyshop.model.product.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Spliterators;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class SearchService {
    private final StorageService storageService;

    public SearchService(StorageService storageService) {
        this.storageService = storageService;
    }

    // Поиск товаров по части названия
    public List<Product> searchProductsByName(String term) {
        if (term.isBlank()) {
            throw new IllegalArgumentException("Search term must not be blank.");
        }

        return StreamSupport.stream(storageService.getAllProducts().spliterator(), false)
                .filter(p -> p.getName().toLowerCase().contains(term.toLowerCase()))
                .collect(Collectors.toList());
    }
}