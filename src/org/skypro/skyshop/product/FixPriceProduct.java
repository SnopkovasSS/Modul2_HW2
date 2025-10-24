package org.skypro.skyshop.product;

public class FixPriceProduct extends Product {
    private static final double FIXED_DISCOUNT = 0.1;  // Фиксированная скидка 10%

    // Конструктор: теперь с name + price (как в других подклассах)
    public FixPriceProduct(String name, double price) {
        super(name, price, true);  // Вызываем super с special = true (скидочный товар)
    }

    @Override
    public double getPrice() {
        return super.getPrice() * (1.0 - FIXED_DISCOUNT);  // Базовая цена минус 10%
    }

    @Override
    public boolean isSpecial() {
        return true;  // Товар с фиксированной скидкой — специальный
    }

    @Override
    public String toString() {
        double finalPrice = getPrice();  // Цена с фиксированной скидкой
        return getName() + ": " + finalPrice + " (фикс скидка 10%)";  // "Молоко: 54.0 (фикс скидка 10%)"
    }
}

