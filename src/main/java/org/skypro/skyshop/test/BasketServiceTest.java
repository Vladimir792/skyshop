package org.skypro.skyshop.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.BasketItem;
import org.skypro.skyshop.model.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.service.BasketService;
import org.skypro.skyshop.service.StorageService;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class BasketServiceTest {

    @Mock
    private ProductBasket productBasket;

    @Mock
    private StorageService storageService;

    @InjectMocks
    private BasketService basketService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testAddNonExistingProduct() {
        UUID productId = UUID.randomUUID();
        when(storageService.getProductById(productId)).thenThrow(new NoSuchProductException("Product not found"));

        assertThrows(NoSuchProductException.class, () -> basketService.addToBasket(productId));
    }

    @Test
    public void testAddExistingProduct() {
        UUID productId = UUID.randomUUID();
        Product product = new SimpleProduct(productId, "Test Product", 100);
        when(storageService.getProductById(productId)).thenReturn(Optional.of(product));

        basketService.addToBasket(productId);

        verify(productBasket).addProduct(productId);
    }

    @Test
    public void testGetUserBasketEmpty() {
        when(productBasket.getAllProducts()).thenReturn(Map.of());

        UserBasket userBasket = basketService.getUserBasket();

        assertEquals(0, userBasket.getItems().size());
    }

    @Test
    public void testGetUserBasketWithProducts() {
        UUID productId = UUID.randomUUID();
        Product product = new SimpleProduct(productId, "Test Product", 100);
        List<BasketItem> basketItems = new ArrayList<>();
        basketItems.add(new BasketItem(product, 1));

        when(productBasket.getAllProducts()).thenReturn(Map.of(productId, 1));
        when(storageService.getProductById(productId)).thenReturn(Optional.of(product));

        UserBasket userBasket = basketService.getUserBasket();

        assertEquals(1, userBasket.getItems().size());
        assertEquals(product, userBasket.getItems().get(0).getProduct());
    }
}