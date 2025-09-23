package org.skypro.skyshop.product;

import org.skypro.skyshop.basket.ProductBasket;

public class App {
    public static void main(String[] args) {
        ProductBasket basket = new ProductBasket();

        Product bread = new Product("Хлеб", 50);
        Product milk = new Product("Молоко", 80);
        Product butter = new Product("Масло", 120);
        Product cheese = new Product("Сыр", 200);
        Product apple = new Product("Яблоко", 30);
        Product banana = new Product("Банан", 40);

        // Добавление продуктов в корзину
        basket.addProduct(bread);
        basket.addProduct(milk);
        basket.addProduct(butter);
        basket.addProduct(cheese);
        basket.addProduct(apple);

        // Попытка добавить продукт, когда корзина полна
        basket.addProduct(banana); // Ожидаем: "Невозможно добавить продукт"

        // Печать содержимого корзины
        basket.printProducts();

        // Получение стоимости корзины
        System.out.println("Общая стоимость: " + basket.getTotalPrice());

        // Поиск товара, который есть в корзине
        System.out.println("Есть ли Молоко? " + basket.containsProduct("Молоко"));

        // Поиск товара, которого нет в корзине
        System.out.println("Есть ли Апельсин? " + basket.containsProduct("Апельсин"));

        // Очистка корзины
        basket.clear();

        // Печать содержимого пустой корзины
        basket.printProducts();

        // Получение стоимости пустой корзины
        System.out.println("Общая стоимость после очистки: " + basket.getTotalPrice());

        // Поиск товара по имени в пустой корзине
        System.out.println("Есть ли Хлеб? " + basket.containsProduct("Хлеб"));
    }
}

