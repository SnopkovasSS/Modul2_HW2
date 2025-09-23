package org.skypro.skyshop.product;

import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.basket.ProductBasket;

public class App {
    public static void main(String[] args) {
        ProductBasket basket = new ProductBasket();

        // Обычные товары (SimpleProduct)
        SimpleProduct bread = new SimpleProduct("Хлеб", 50.0);
        SimpleProduct butter = new SimpleProduct("Масло", 120.0);
        SimpleProduct apple = new SimpleProduct("Яблоко", 30.0);

        // Товар со скидкой (DiscountedProduct)
        DiscountedProduct discountedCheese = new DiscountedProduct("Сыр", 200.0, 25);  // Базовая 200, скидка 25% → цена 150.0

        // Товар с фиксированной ценой (FixPriceProduct)
        FixPriceProduct fixedMilk = new FixPriceProduct("Молоко фикс");

        // Добавление в корзину (5 слотов)
        basket.addProduct(bread);
        basket.addProduct(butter);
        basket.addProduct(apple);
        basket.addProduct(discountedCheese);
        basket.addProduct(fixedMilk);

        // Попытка переполнения
        SimpleProduct banana = new SimpleProduct("Банан", 40.0);
        basket.addProduct(banana);  // "Невозможно добавить продукт"

        // Печать корзины
        basket.printProducts();  // Ожидаемый вывод ниже!

        // Проверка методов
        System.out.println("Общая стоимость: " + basket.getTotalPrice());  //
        System.out.println("Есть ли Сыр? " + basket.containsProduct("Сыр"));  // true
        System.out.println("Есть ли Банан? " + basket.containsProduct("Банан"));  // false

        // Очистка и финал
        basket.clear();
        basket.printProducts();  // "в корзине пусто"
        System.out.println("Стоимость после очистки: " + basket.getTotalPrice());
        System.out.println("Есть ли Хлеб после очистки? " + basket.containsProduct("Хлеб"));
    }
}


