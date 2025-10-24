package org.skypro.skyshop;

import org.skypro.skyshop.SearchEngine;
import org.skypro.skyshop.entities.Article;
import org.skypro.skyshop.interfaces.Searchable;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.SimpleProduct;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        System.out.println("=== Тест SearchEngine (пункт 4) ===");

        // Один SearchEngine (ёмкость 10, для 6 товаров + 3 статей)
        SearchEngine engine = new SearchEngine(10);

        // Добавляем все товары (из проверки методов: разные типы)
        engine.add(new SimpleProduct("Яблоко", 30.0));
        engine.add(new DiscountedProduct("Сыр", 200.0, 25));  // Скидка 25%
        engine.add(new FixPriceProduct("Молоко", 60.0));       // Фикс 10%
        engine.add(new SimpleProduct("Хлеб", 50.0));
        engine.add(new DiscountedProduct("Вода", 20.0, 0));    // Без реальной скидки
        engine.add(new SimpleProduct("Масло", 100.0));

        // Добавляем несколько статей
        engine.add(new Article("О яблоках", "Яблоки — полезный фрукт, богатый витаминами C и K."));
        engine.add(new Article("О сыре", "Сыр — молочный продукт с высоким содержанием кальция."));
        engine.add(new Article("О молоке", "Молоко полезно для костей, содержит белок и кальций."));

        System.out.println("Добавлено товаров: 6, статей: 3. Общий размер: " + engine.getCurrentSize());

        // Демонстрация поиска: 3 вызова с разными query (ignore case, contains)
        Searchable[] results1 = engine.search("яблок");  // Найдёт Яблоко + статью О яблоках
        System.out.println("\nПоиск 'яблок': " + Arrays.toString(results1));
        printResults(results1);

        Searchable[] results2 = engine.search("молок");  // Найдёт Молоко + статью О молоке
        System.out.println("\nПоиск 'молок': " + Arrays.toString(results2));
        printResults(results2);

        Searchable[] results3 = engine.search("хлеб");  // Найдёт только Хлеб
        System.out.println("\nПоиск 'хлеб': " + Arrays.toString(results3));
        printResults(results3);

        // Опционально: пустой поиск
        Searchable[] results4 = engine.search("");  // Все null
        System.out.println("\nПустой поиск: " + Arrays.toString(results4));
        printResults(results4);  // Ничего не выведет
    }

    // Вспомогательный метод: вывод non-null результатов (static, для main)
    private static void printResults(Searchable[] results) {
        for (Searchable item : results) {
            if (item != null) {
                System.out.println("  - " + item.getStringRepresentation());
            }
        }
    }
}