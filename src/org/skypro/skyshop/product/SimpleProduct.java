package org.skypro.skyshop.product;

public class SimpleProduct extends Product {
    // Конструктор: вызывает super из Product
    public SimpleProduct(String name, double price) {
        super(name, price);  // Инициализирует name, price, special=false
    }

    @Override
    public double getPrice() {
        return super.getPrice();  // Базовая цена, без скидок
    }

    @Override
    public boolean isSpecial() {
        return false;  // Обычный товар
    }

    @Override
    public String toString() {
        return getName() + ": " + getPrice();  // "Яблоко: 30.0"
    }
}
