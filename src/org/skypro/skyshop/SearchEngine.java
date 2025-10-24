package org.skypro.skyshop;

import org.skypro.skyshop.interfaces.Searchable;

public class SearchEngine {
    private final Searchable[] items;  // Массив для товаров + статей
    private int currentSize = 0;       // Текущий размер (сколько добавлено)

    // Конструктор: заданный размер (ёмкость)
    public SearchEngine(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Ёмкость должна быть положительной");
        }
        this.items = new Searchable[capacity];
    }

    // Добавляет элемент (если место есть)
    public void add(Searchable searchable) {
        if (currentSize < items.length) {
            items[currentSize++] = searchable;
        } else {
            System.out.println("SearchEngine полон — нельзя добавить больше элементов");
        }
    }

    // Поиск: первые 5 совпадений (или меньше, с null), ignore case, break после 5
    public Searchable[] search(String query) {
        if (query == null || query.trim().isEmpty()) {
            return new Searchable[5];  // Пустой запрос — пустой результат (все null)
        }

        Searchable[] results = new Searchable[5];  // Фиксированный размер 5
        int foundCount = 0;
        String lowerQuery = query.toLowerCase().trim();

        // Перебор всех элементов (для каждого проверяем contains в getSearchTerm)
        for (int i = 0; i < currentSize; i++) {
            if (items[i] != null) {
                String searchTerm = items[i].getSearchTerm().toLowerCase();
                if (searchTerm.contains(lowerQuery)) {
                    results[foundCount] = items[i];
                    foundCount++;
                    if (foundCount == 5) {
                        break;  // Прерываем после 5 совпадений
                    }
                }
            }
        }

        // Если меньше 5 — заполняем остальное null (по заданию)
        // (уже null по умолчанию, но для ясности)
        return results;
    }

    // Опционально: геттер для текущего размера (для отладки)
    public int getCurrentSize() {
        return currentSize;
    }
}


