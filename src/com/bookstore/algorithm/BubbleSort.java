
package com.bookstore.algorithm;

import com.bookstore.model.Book;
import java.util.List;
import java.util.ArrayList;

public class BubbleSort {

    public static List<Book> sort(List<Book> books) {

        List<Book> sortedBooks = new ArrayList<>(books);

        int n = sortedBooks.size();

        for (int i = 0; i < n - 1; i++) {

            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {

                if (sortedBooks.get(j).getPrice() >
                        sortedBooks.get(j + 1).getPrice()) {

                    Book temp = sortedBooks.get(j);

                    sortedBooks.set(j, sortedBooks.get(j + 1));
                    sortedBooks.set(j + 1, temp);

                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }

        return sortedBooks;
    }
}
