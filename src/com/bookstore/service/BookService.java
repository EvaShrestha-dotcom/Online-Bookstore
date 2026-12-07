package com.bookstore.service;

import com.bookstore.model.Book;
import com.bookstore.repository.BookRepository;
import com.bookstore.algorithm.LinearSearch;
import com.bookstore.algorithm.BinarySearch;
import java.util.Comparator;
import com.bookstore.algorithm.HashSearch;
import java.util.HashMap;
import java.util.Map;
import com.bookstore.algorithm.CountingSort;
import java.io.IOException;
import java.util.ArrayList;
import com.bookstore.algorithm.MergeSort;
import com.bookstore.algorithm.BubbleSort;
import java.util.List;

public class BookService {

    private final BookRepository repository = new BookRepository();

    private final List<Book> books;
    private final List<Book> sortedBooks;
    private final Map<String, Book> bookMap = new HashMap<>();

    public BookService() throws IOException {

        this.books = repository.loadBooks();

        this.sortedBooks = new ArrayList<>(books);

        sortedBooks.sort(Comparator.comparing(Book::getIsbn));

        for (Book book : books) {
            bookMap.putIfAbsent(book.getIsbn(), book);
        }
    }

    public boolean addBook(Book newBook) throws IOException {
        for (Book book : books) {
            if (book.getIsbn().equals(newBook.getIsbn())) {
                //prevents book duplication
                return false;
            }
        }
        books.add(newBook);
        repository.saveBooks(books);

        sortedBooks.add(newBook);
        sortedBooks.sort(Comparator.comparing(Book::getIsbn));

        bookMap.put(newBook.getIsbn(), newBook);

        return true;
    }

    public boolean updateBook(Book updatedBook) throws IOException {
        for (Book book : books) {
            if (book.getIsbn().equals(updatedBook.getIsbn())) {

                book.setTitle(updatedBook.getTitle());
                book.setAuthor(updatedBook.getAuthor());
                book.setPublicationYear(updatedBook.getPublicationYear());
                book.setPublisher(updatedBook.getPublisher());
                book.setImageUrl(updatedBook.getImageUrl());
                book.setQuantity(updatedBook.getQuantity());
                book.setPrice(updatedBook.getPrice());
                book.setCategory(updatedBook.getCategory());

                repository.saveBooks(books);

                return true;
            }
        }
        return false;
    }

    public Book searchByIsbn(String isbn) throws IOException {
        return LinearSearch.search(books, isbn);
    }

    public Book binarySearchByIsbn(String isbn) {
        return BinarySearch.search(sortedBooks, isbn);
    }

    public Book hashSearchByIsbn(String isbn) {
        return HashSearch.search(bookMap, isbn);
    }

    public List<Book> searchByTitle(String title) throws IOException {
        List<Book> results = new ArrayList<>();

        for (Book book : books) {
            if (book.getTitle().toLowerCase()
                    .contains(title.toLowerCase())) {
                results.add(book);
            }
        }

        return results;
    }
    //passing all the books from out dataset to CountingSort
    public List<Book> countingSortByPrice() {
        return CountingSort.sort(books);
    }

    public List<Book> mergeSortByPrice() {
        return MergeSort.sort(books);
    }

    public List<Book> countingSortByPrice(int limit) {
        return CountingSort.sort(
                books.subList(0, Math.min(limit, books.size())));
    }

    public List<Book> mergeSortByPrice(int limit) {
        return MergeSort.sort(
                books.subList(0, Math.min(limit, books.size())));
    }

    public List<Book> bubbleSortByPrice(int limit) {
        return BubbleSort.sort(
                books.subList(0, Math.min(limit, books.size())));
    }


}


