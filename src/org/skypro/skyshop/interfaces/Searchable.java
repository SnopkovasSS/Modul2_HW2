package org.skypro.skyshop.interfaces;

public interface Searchable {
    // Метод получения термина поиска (текст для contains-поиска)
    String getSearchTerm();

    // Метод получения типа контента (PRODUCT или ARTICLE)
    String getContentType();

    // Метод получения имени объекта
    String getName();

    // Default-метод: преобразование в строку вида "имя — тип" (не toString!)
    default String getStringRepresentation() {
        return getName() + " — " + getContentType();
    }
}

