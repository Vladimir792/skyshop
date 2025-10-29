package org.skypro.skyshop.controller;

import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.service.SearchService;
import org.skypro.skyshop.service.StorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ShopController {
    private final StorageService storageService;
    private final SearchService searchService;


    @Autowired
    public ShopController(StorageService storageService,
                          SearchService searchService) {
        this.storageService = storageService;
        this.searchService = searchService;
    }

    /* Остальные методы остаются прежними... */

    /**
     * Выполнение поиска по переданной строке
     *
     * @param pattern — искомая строка
     * @return список результатов поиска
     */
    @GetMapping("/search")
    public List<SearchResult> search(@RequestParam("pattern") String pattern) {
        return searchService.search(pattern);
    }
}