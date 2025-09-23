package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

public class ProductBasket {
    private Product[] products = new Product[5];  // Фиксированный массив на 5 товаров

    public void addProduct(Product product) {
        // Добавляем в первый свободный слот (null)
        for (int i = 0; i < products.length; i++) {
            if (products[i] == null) {
                products[i] = product;
                return;  // Успешно добавили
            }
        }
        // Если все слоты заполнены
        System.out.println("Невозможно добавить продукт");
    }

    public double getTotalPrice() {
        // Сумма цен всех товаров (учитывая скидки/фикс через полиморфизм)
        double total = 0.0;
        for (Product p : products) {
            if (p != null) {
                total += p.getPrice();
            }
        }
        return total;
    }

    public void printProducts() {
        // Новый формат вывода: используем toString() для каждого товара
        boolean empty = true;
        int specialCount = 0;

        for (Product p : products) {
            if (p != null) {
                System.out.println(p.toString());  // Форматированный вывод: "Хлеб: 50.0" или "Сыр: 150.0 (25%)"
                empty = false;
                if (p.isSpecial()) {
                    specialCount++;  // Считаем специальные (скидка/фикс)
                }
            }
        }

        if (empty) {
            System.out.println("в корзине пусто");
        } else {
            System.out.println("Итого: " + getTotalPrice());
            System.out.println("Специальных товаров: " + specialCount);
        }
    }

    public boolean containsProduct(String name) {
        // Проверка наличия товара по имени (игнорируем регистр? Нет, строго equals)
        for (Product p : products) {
            if (p != null && p.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    public void clear() {
        // Очистка: все слоты в null
        for (int i = 0; i < products.length; i++) {
            products[i] = null;
        }
    }

    // Опциональный getter для продуктов (для отладки или JSP в веб-версии)
    public Product[] getProducts() {
        return products;
    }
}
