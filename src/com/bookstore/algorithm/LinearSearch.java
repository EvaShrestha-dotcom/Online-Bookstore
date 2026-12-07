
package com.bookstore.algorithm;

import com.bookstore.model.Book;
import java.util.List;

public class LinearSearch {

    public static Book search(List<Book> books, String isbn) {

        for (Book book : books) {

            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }

        return null;
    }
}
