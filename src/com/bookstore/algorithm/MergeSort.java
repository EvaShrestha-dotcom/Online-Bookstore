
package com.bookstore.algorithm;

import com.bookstore.model.Book;
import java.util.List;
import java.util.ArrayList;

public class MergeSort {

    public static List<Book> sort(List<Book> books) {

        if (books.size() <= 1) {
            return new ArrayList<>(books);
        }

        int mid = books.size() / 2;

        List<Book> left = sort(books.subList(0, mid));
        List<Book> right = sort(books.subList(mid, books.size()));

        return merge(left, right);
    }

    private static List<Book> merge(List<Book> left,
                                    List<Book> right) {

        List<Book> result = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i < left.size() && j < right.size()) {

            if (left.get(i).getPrice() <= right.get(j).getPrice()) {
                result.add(left.get(i));
                i++;
            } else {
                result.add(right.get(j));
                j++;
            }
        }

        while (i < left.size()) {
            result.add(left.get(i));
            i++;
        }

        while (j < right.size()) {
            result.add(right.get(j));
            j++;
        }

        return result;
    }
}
