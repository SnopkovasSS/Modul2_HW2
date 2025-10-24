package org.skypro.skyshop.entities;

import org.skypro.skyshop.interfaces.Searchable;  // Импорт интерфейса

public class Article implements Searchable {
    private final String title;  // Название статьи
    private final String text;   // Текст статьи

    // Конструктор (immutable)
    public Article(String title, String text) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Название статьи не может быть пустым");
        }
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Текст статьи не может быть пустым");
        }
        this.title = title.trim();
        this.text = text.trim();
    }

    // Геттеры
    public String getTitle() {
        return title;
    }

    public String getText() {
        return text;
    }

    // Реализация Searchable: пункт 2 для статей
    @Override
    public String getSearchTerm() {
        return toString();  // Название + текст (из toString())
    }

    @Override
    public String getContentType() {
        return "ARTICLE";  // Тип: ARTICLE
    }

    @Override
    public String getName() {
        return title;  // Имя = название статьи
    }

    // toString() по пункту 1: "Название\nТекст"
    @Override
    public String toString() {
        return title + "\n" + text;
    }

    // getStringRepresentation() — default из интерфейса: "имя — тип" ("О яблоках — ARTICLE")
}
