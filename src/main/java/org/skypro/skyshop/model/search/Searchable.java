package org.skypro.skyshop.model.search;

import java.util.UUID;


public interface Searchable {
    UUID getId();                   // Возвращает уникальный идентификатор
    String getSearchTerm();         // Ключевое слово для поиска
    String getContentType();        // Тип объекта (например, ARTICLE или PRODUCT)
}