package org.skypro.skyshop.product;

public abstract class Product {
    private String name;

    public Product(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double getPrice();

    // Абстрактный: true, если товар специальный (скидка или фиксированная цена)
    public abstract boolean isSpecial();
}














