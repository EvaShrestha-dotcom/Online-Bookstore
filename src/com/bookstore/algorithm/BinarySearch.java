
package com.bookstore.algorithm;

import com.bookstore.model.Book;
import java.util.List;

public class BinarySearch {

    public static Book search(List<Book> books, String isbn) {

        int low = 0;
        int high = books.size() - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            Book book = books.get(mid);

            int comparison = book.getIsbn().compareTo(isbn);

            if (comparison == 0) {
                return book;
            } else if (comparison < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return null;
    }
}
