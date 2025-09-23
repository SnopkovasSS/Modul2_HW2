package org.skypro.skyshop.product;

public class DiscountedProduct extends Product {
    private double basePrice;
    private int discount;

    public DiscountedProduct(String name, double basePrice, int discount) {
        super(name);
        this.basePrice = basePrice;
        this.discount = discount;
    }

    @Override
    public double getPrice() {
        return basePrice * (100.0 - discount) / 100.0;
    }

    @Override
    public boolean isSpecial() {
        return true;  // Специальный (скидка)
    }

    @Override
    public String toString() {
        return getName() + ": " + getPrice() + " (" + discount + "%)";  // "Молоко со скидкой: 64.0 (20%)"
    }
}
