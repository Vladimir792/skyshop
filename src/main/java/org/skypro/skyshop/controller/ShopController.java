package org.skypro.skyshop.controller;

import org.skypro.skyshop.model.UserBasket;
import org.skypro.skyshop.service.BasketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
public class ShopController {
    private final BasketService basketService;

    @Autowired
    public ShopController(BasketService basketService) {
        this.basketService = basketService;
    }

    /**
     * Обработчик GET-запроса для добавления товара в корзину.
     *
     * @param id Идентификатор товара
     * @return Сообщение об успешном добавлении или ошибка, если товар не найден
     */
    @GetMapping("/basket/{id}")
    public ResponseEntity<String> addProduct(@PathVariable("id") UUID id) {
        try {
            basketService.addToBasket(id);
            return new ResponseEntity<>("Продукт успешно добавлен!", HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Обработчик GET-запроса для получения текущего состояния корзины.
     *
     * @return Пользовательская корзина с информацией обо всех товарах и суммой покупки
     */
    @GetMapping("/basket")
    public ResponseEntity<UserBasket> getUserBasket() {
        UserBasket userBasket = basketService.getUserBasket();
        return new ResponseEntity<>(userBasket, HttpStatus.OK);
    }
}