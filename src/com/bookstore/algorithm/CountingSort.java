
package com.bookstore.algorithm;

import com.bookstore.model.Book;
import java.util.List;
import java.util.ArrayList;

public class CountingSort {

    public static List<Book> sort(List<Book> books) {

        if (books.isEmpty()) {
            return new ArrayList<>();
        }

        int max = 0;

        // Finding the highest price in cents
        //converting into cent example $12.50 -> 1250 cent
        for (Book book : books) {
            int price = (int) Math.round(book.getPrice() * 100);

            if (price > max) {
                max = price;
            }
        }

        int[] count = new int[max + 1];

        // Count each price
        for (Book book : books) {
            int price = (int) Math.round(book.getPrice() * 100);
            count[price]++;
        }

        // Calculate cumulative counts
        for (int i = 1; i < count.length; i++) {
            count[i] += count[i - 1];
        }

        Book[] output = new Book[books.size()];

        // Place books in sorted order
        for (int i = books.size() - 1; i >= 0; i--) {

            Book book = books.get(i);
            int price = (int) Math.round(book.getPrice() * 100);

            output[count[price] - 1] = book;
            count[price]--;
        }

        List<Book> sortedBooks = new ArrayList<>();

        for (Book book : output) {
            sortedBooks.add(book);
        }

        return sortedBooks;
    }
}
