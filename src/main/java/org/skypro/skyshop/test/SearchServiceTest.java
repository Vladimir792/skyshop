package org.skypro.skyshop.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.skypro.skyshop.model.search.Searchable;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.service.SearchService;
import org.skypro.skyshop.service.StorageService;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class SearchServiceTest {

    @Mock
    private StorageService storageService;

    @InjectMocks
    private SearchService searchService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testSearchWhenNoObjectsInStorage() {
        when(storageService.getAllSearchables()).thenReturn(new ArrayList<>());

        List<Searchable> result = searchService.search("test");

        assertEquals(0, result.size());
    }

    @Test
    public void testSearchWhenNoMatchingObjects() {
        List<Searchable> searchables = new ArrayList<>();
        searchables.add(new SimpleProduct(UUID.randomUUID(), "Product 1", 100));
        searchables.add(new Article(UUID.randomUUID(), "Article 1", "Content 1"));

        when(storageService.getAllSearchables()).thenReturn(searchables);

        List<Searchable> result = searchService.search("test");

        assertEquals(0, result.size());
    }

    @Test
    public void testSearchWhenMatchingObject() {
        List<Searchable> searchables = new ArrayList<>();
        searchables.add(new SimpleProduct(UUID.randomUUID(), "Product 1", 100));
        searchables.add(new Article(UUID.randomUUID(), "Article 1", "Content 1"));
        searchables.add(new SimpleProduct(UUID.randomUUID(), "Test Product", 200));

        when(storageService.getAllSearchables()).thenReturn(searchables);

        List<Searchable> result = searchService.search("test");

        assertEquals(1, result.size());
        assertEquals("Test Product", result.get(0).getSearchTerm());
    }
}