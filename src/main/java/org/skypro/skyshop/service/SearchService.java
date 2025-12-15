package org.skypro.skyshop.service;

import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SearchService {

    private final StorageService storageService;

    public SearchService(StorageService storageService) {
        this.storageService = storageService;
    }

    // Поиск товаров по части названия
    public List<Searchable> search(String query) {
        List<Searchable> searchables = storageService.getAllSearchables();
        List<Searchable> result = new ArrayList<>();

        for (Searchable searchable : searchables) {
            if (searchable.getSearchTerm().contains(query)) {
                result.add(searchable);
            }
        }

        return result;
    }
}