
package com.bookstore.algorithm;

import com.bookstore.model.Book;
import java.util.Map;

public class HashSearch {

    public static Book search(Map<String, Book> books,
                              String isbn) {

        return books.get(isbn);
    }
}
