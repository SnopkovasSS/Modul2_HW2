package org.skypro.skyshop.product;

import org.skypro.skyshop.interfaces.Searchable;

public abstract class Product implements Searchable {
    protected final String name;       // Немодифицируемое: имя товара (final — инициализация в конструкторе)
    protected final double price;      // Немодифицируемое: базовая цена (final)
    protected final boolean special;   // Специальный товар? (final)

    // Базовый конструктор: name + price, special = false
    public Product(String name, double price) {
        this(name, price, false);  // Вызываем расширенный, special = false по умолчанию
    }

    // Расширенный конструктор: name + price + special (инициализирует все final)
    public Product(String name, double price, boolean special) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя товара не может быть пустым");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Цена не может быть отрицательной");
        }
        this.name = name.trim();
        this.price = price;
        this.special = special;  // Инициализация final напрямую (без переустановки)
    }

    // Геттеры (read-only, immutable)
    @Override
    public String getName() {  // @Override из Searchable
        return name;
    }

    public double getPrice() {
        return price;  // Базовая цена (подклассы переопределяют @Override)
    }

    public boolean isSpecial() {
        return special;
    }

    // Реализация Searchable для товаров (пункт 2)
    @Override
    public String getSearchTerm() {
        return getName();  // Поиск по имени товара
    }

    @Override
    public String getContentType() {
        return "PRODUCT";  // Тип: PRODUCT
    }

    // getStringRepresentation() — default из Searchable, используется автоматически
}











