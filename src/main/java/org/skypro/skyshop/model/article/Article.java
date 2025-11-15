package org.skypro.skyshop.model.article;

import org.skypro.skyshop.model.search.Searchable;
import com.fasterxml.jackson.annotation.JsonIgnore;


import java.util.Objects;
import java.util.UUID;

public class Article implements Searchable {
    private final UUID id;           // Идентификатор статьи
    private final String title;      // Заголовок статьи
    private final String content;    // Содержимое статьи

    public Article(UUID id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
    }

    @Override
    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    @JsonIgnore
    @Override
    public String getSearchTerm() {
        return title + " " + content; // Поисковая фраза состоит из заголовка и содержимого
    }

    @JsonIgnore
    @Override
    public String getContentType() {
        return "ARTICLE";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Article other)) return false;
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Статья{" +
                "ID=" + id +
                ", заголовок='" + title + '\'' +
                ", содержание='" + content + '\'' +
                '}';
    }
}