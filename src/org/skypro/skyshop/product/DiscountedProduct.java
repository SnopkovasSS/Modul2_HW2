package org.skypro.skyshop.product;

public class DiscountedProduct extends Product {
    private final int discount;  // Процент скидки (локальное поле)

    // Конструктор: super + проверка скидки
    public DiscountedProduct(String name, double price, int discount) {
        super(name, price, true);  // special = true
        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException("Скидка должна быть от 0 до 100%");
        }
        this.discount = discount;
    }

    @Override
    public double getPrice() {
        return super.getPrice() * (1.0 - discount / 100.0);  // Базовая минус %
    }

    @Override
    public boolean isSpecial() {
        return true;  // Скидочный — специальный
    }

    @Override
    public String toString() {
        return getName() + ": " + getPrice() + " (скидка " + discount + "%)";  // "Сыр: 150.0 (скидка 25%)"
    }
}