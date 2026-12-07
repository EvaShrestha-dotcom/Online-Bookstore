
package com.bookstore;

import com.bookstore.model.Book;
import com.bookstore.service.BookService;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);
        BookService service = new BookService();

        while (true) {

            System.out.println("\n===== ONLINE BOOKSTORE =====");
            System.out.println("1. Add a new book");
            System.out.println("2. Modify a book");
            System.out.println("3. Search by ISBN");
            System.out.println("4. Search by title");
            System.out.println("5. Sort books by price");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    addBook(scanner, service);
                    break;

                case "2":
                    modifyBook(scanner, service);
                    break;

                case "3":
                    searchByIsbn(scanner, service);
                    break;

                case "4":
                    searchByTitle(scanner, service);
                    break;

                case "5":
                    selectSortingAlgorithm(scanner, service);
                    break;

                case "6":
                    System.out.println("Thank you for visiting!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void addBook(Scanner scanner, BookService service)
            throws IOException {

        System.out.println("\n===== ADD NEW BOOK =====");

        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        System.out.print("Enter author: ");
        String author = scanner.nextLine();

        System.out.print("Enter publication year: ");
        String year = scanner.nextLine();

        System.out.print("Enter publisher: ");
        String publisher = scanner.nextLine();

        System.out.print("Enter image URL (optional): ");
        String imageUrl = scanner.nextLine();

        try {
            System.out.print("Enter price: ");
            double price = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter quantity: ");
            int quantity = Integer.parseInt(scanner.nextLine());

            if (!isValidPrice(price)) {
                System.out.println("Price must be between $0 and $100 with up to two decimal places.");
                return;
            }

            if (quantity < 0) {
                System.out.println("Quantity cannot be negative.");
                return;
            }

            System.out.print("Enter category: ");
            String category = scanner.nextLine();


            if (isbn.isBlank() || title.isBlank()
                    || author.isBlank() || publisher.isBlank()
                    || category.isBlank()) {

                System.out.println("Required fields cannot be empty!");
                return;
            }

            if (!year.matches("\\d{4}")) {
                System.out.println("Enter a valid publication year!");
                return;
            }

            Book book = new Book(
                    isbn,
                    title,
                    author,
                    year,
                    publisher,
                    imageUrl,
                    price,
                    quantity,
                    category
            );

            if (service.addBook(book)) {
                System.out.println("Book added successfully!");
            } else {
                System.out.println("ISBN already exists!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numeric values.");
        }
    }


    private static void modifyBook(Scanner scanner, BookService service)
            throws IOException {

        System.out.println("\n===== MODIFY BOOK =====");

        System.out.print("Enter ISBN of the book: ");
        String isbn = scanner.nextLine();

        Book originalBook = service.searchByIsbn(isbn);

        if (originalBook == null) {
            System.out.println("Book not found!");
            return;
        }

        Book book = new Book(
                originalBook.getIsbn(),
                originalBook.getTitle(),
                originalBook.getAuthor(),
                originalBook.getPublicationYear(),
                originalBook.getPublisher(),
                originalBook.getImageUrl(),
                originalBook.getPrice(),
                originalBook.getQuantity(),
                originalBook.getCategory()
        );

        System.out.println("Book found: " + book.getTitle());
        System.out.println("Press Enter to keep the existing value.");

        System.out.print("Title (" + book.getTitle() + "): ");
        String title = scanner.nextLine();
        if (!title.isBlank()) {
            book.setTitle(title);
        }

        System.out.print("Author (" + book.getAuthor() + "): ");
        String author = scanner.nextLine();
        if (!author.isBlank()) {
            book.setAuthor(author);
        }

        System.out.print("Publication year (" + book.getPublicationYear() + "): ");
        String year = scanner.nextLine();
        if (!year.isBlank()) {
            if (!year.matches("\\d{4}")) {
                System.out.println("Enter a valid publication year!");
                return;
            }

            book.setPublicationYear(year);
        }

        System.out.print("Publisher (" + book.getPublisher() + "): ");
        String publisher = scanner.nextLine();
        if (!publisher.isBlank()) {
            book.setPublisher(publisher);
        }

        System.out.print("Image URL (" + book.getImageUrl() + "): ");
        String imageUrl = scanner.nextLine();
        if (!imageUrl.isBlank()) {
            book.setImageUrl(imageUrl);
        }

        try {
            System.out.print("Price (" + book.getPrice() + "): ");
            String price = scanner.nextLine();

            if (!price.isBlank()) {
                double newPrice = Double.parseDouble(price);

                if (!isValidPrice(newPrice)) {
                    System.out.println("Price must be between $0 and $100 with up to two decimal places.");
                    return;
                }

                book.setPrice(newPrice);
            }

            System.out.print("Quantity (" + book.getQuantity() + "): ");
            String quantity = scanner.nextLine();

            if (!quantity.isBlank()) {
                int newQuantity = Integer.parseInt(quantity);

                if (newQuantity < 0) {
                    System.out.println("Invalid quantity!");
                    return;
                }

                book.setQuantity(newQuantity);
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input!");
            return;
        }

        System.out.print("Category (" + book.getCategory() + "): ");
        String category = scanner.nextLine();

        if (!category.isBlank()) {
            book.setCategory(category);
        }

        if (service.updateBook(book)) {
            System.out.println("Book updated successfully!");
        } else {
            System.out.println("Book update failed!");
        }
    }




    private static void searchByIsbn(Scanner scanner, BookService service)
            throws IOException {

        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine().trim();

        // Linear Search
        long linearStart = System.nanoTime();
        Book linearResult = service.searchByIsbn(isbn);
        long linearTime = System.nanoTime() - linearStart;

        // Binary Search
        long binaryStart = System.nanoTime();
        Book binaryResult = service.binarySearchByIsbn(isbn);
        long binaryTime = System.nanoTime() - binaryStart;

        // Hash Search
        long hashStart = System.nanoTime();
        Book hashResult = service.hashSearchByIsbn(isbn);
        long hashTime = System.nanoTime() - hashStart;

        if (linearResult != null) {
            displayBook(linearResult);
        } else {
            System.out.println("Book not found!");
        }

        System.out.println("\n===== SEARCH COMPARISON =====");

        System.out.println("\nLinear Search: O(n)");
        System.out.println("Execution Time: " + linearTime + " ns");
        System.out.printf("Execution Time: %.6f ms%n",
                linearTime / 1_000_000.0);
        System.out.println("Book found: " + (linearResult != null));

        System.out.println("\nBinary Search: O(log n)");
        System.out.println("Execution Time: " + binaryTime + " ns");
        System.out.printf("Execution Time: %.6f ms%n",
                binaryTime / 1_000_000.0);
        System.out.println("Book found: " + (binaryResult != null));

        System.out.println("\nHash Search: Average O(1)");
        System.out.println("Execution Time: " + hashTime + " ns");
        System.out.printf("Execution Time: %.6f ms%n",
                hashTime / 1_000_000.0);
        System.out.println("Book found: " + (hashResult != null));
    }

    private static void searchByTitle(Scanner scanner, BookService service)
            throws IOException {

        System.out.print("Enter book title: ");
        String title = scanner.nextLine().trim();

        if (title.isBlank()) {
            System.out.println("Please enter a title.");
            return;
        }

        List<Book> results = service.searchByTitle(title);

        if (results.isEmpty()) {
            System.out.println("No books found!");
            return;
        }

        System.out.println("Total matches: " + results.size());

        for (Book book : results) {
            displayBook(book);
        }

    }

    private static void displayBook(Book book) {

        System.out.println();
        System.out.println("ISBN: " + book.getIsbn());
        System.out.println("Title: " + book.getTitle());
        System.out.println("Author: " + book.getAuthor());
        System.out.println("Year: " + book.getPublicationYear());
        System.out.println("Publisher: " + book.getPublisher());
        System.out.printf("Price: $%.2f%n", book.getPrice());
        System.out.println("Quantity: " + book.getQuantity());
        System.out.println("Category: " + book.getCategory());
        System.out.println();
    }



    private static void sortByPrice(BookService service, int limit) {

        // Counting Sort
        long countingStart = System.nanoTime();

        List<Book> countingResult = service.countingSortByPrice(limit);

        long countingTime = System.nanoTime() - countingStart;

        // Merge Sort
        long mergeStart = System.nanoTime();

        List<Book> mergeResult = service.mergeSortByPrice(limit);

        long mergeTime = System.nanoTime() - mergeStart;

        // Bubble Sort
        long bubbleStart = System.nanoTime();

        List<Book> bubbleResult = service.bubbleSortByPrice(limit);

        long bubbleTime = System.nanoTime() - bubbleStart;

        System.out.println("\n===== SORTING COMPARISON =====");
        System.out.println("Sorted by: Price (Low to High)");
        System.out.println("Total books: " + countingResult.size());

        System.out.println("\nCounting Sort: O(n + k)");
        System.out.println("\nMerge Sort: O(n log n)");
        System.out.println("\nBubble Sort: O(n²)");

        System.out.println("\nResults match: "
                + (countingResult.equals(mergeResult)
                && mergeResult.equals(bubbleResult)));

        System.out.println("\nFirst 10 sorted books:");

        System.out.println("\n===== PERFORMANCE SUMMARY =====");
        System.out.println("Total books sorted: " + countingResult.size());

        System.out.printf("Counting Sort: %.6f ms%n",
                countingTime / 1_000_000.0);

        System.out.printf("Merge Sort: %.6f ms%n",
                mergeTime / 1_000_000.0);

        System.out.printf("Bubble Sort: %.6f ms%n",
                bubbleTime / 1_000_000.0);

        System.out.println("=====================================");

    }


    private static void selectDatasetSize(Scanner scanner, BookService service,
                                          String algorithm){

        System.out.println("\n===== SELECT DATASET SIZE =====");
        System.out.println("1. Sort 1,000 books");
        System.out.println("2. Sort 5,000 books");
        System.out.println("3. Sort 10,000 books");
        System.out.println("4. Sort 50,000 books");
        System.out.println("5. Sort all books");
        System.out.println("6. Back to main menu");

        System.out.print("Enter your choice: ");

        String choice = scanner.nextLine();

        int limit;

        switch (choice) {
            case "1":
                limit = 1000;
                break;
            case "2":
                limit = 5000;
                break;
            case "3":
                limit = 10000;
                break;
            case "4":
                limit = 50000;
                break;
            case "5":
                limit = Integer.MAX_VALUE;
                break;
            case "6":
                return;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        if (limit > 10000 && (algorithm.equals("3") || algorithm.equals("4"))) {            System.out.println("\nWarning: Bubble Sort may take a long time.");
            System.out.print("Do you want to continue? (Y/N): ");

            if (!scanner.nextLine().trim().equalsIgnoreCase("Y")) {
                return;
            }
        }

        if (algorithm.equals("4")) {
            sortByPrice(service, limit);
        } else {
            sortUsingAlgorithm(service, limit, algorithm);
        }    }


    private static void selectSortingAlgorithm(
            Scanner scanner, BookService service) {

        System.out.println("\n===== SELECT SORTING ALGORITHM =====");
        System.out.println("1. Counting Sort");
        System.out.println("2. Merge Sort");
        System.out.println("3. Bubble Sort");
        System.out.println("4. Compare all three algorithms");
        System.out.println("5. Back to main menu");

        System.out.print("Enter your choice: ");

        String algorithm = scanner.nextLine().trim();

        switch (algorithm) {
            case "1":
            case "2":
            case "3":
            case "4":
                selectDatasetSize(scanner, service, algorithm);
                break;

            case "5":
                return;

            default:
                System.out.println("Invalid choice!");
        }
    }


    private static void sortUsingAlgorithm(BookService service,
                                           int limit,
                                           String algorithm) {

        List<Book> sortedBooks;
        String algorithmName;
        String complexity;

        long start = System.nanoTime();

        switch (algorithm) {

            case "1":
                sortedBooks = service.countingSortByPrice(limit);
                algorithmName = "Counting Sort";
                complexity = "O(n + k)";
                break;

            case "2":
                sortedBooks = service.mergeSortByPrice(limit);
                algorithmName = "Merge Sort";
                complexity = "O(n log n)";
                break;

            case "3":
                sortedBooks = service.bubbleSortByPrice(limit);
                algorithmName = "Bubble Sort";
                complexity = "O(n²)";
                break;

            default:
                System.out.println("Invalid algorithm!");
                return;
        }

        long elapsedNanos = System.nanoTime() - start;

        System.out.println("\n===== SORTING RESULT =====");
        System.out.println("Algorithm: " + algorithmName);
        System.out.println("Sorted by: Price (Low to High)");
        System.out.println("Total books: " + sortedBooks.size());
        System.out.println("Time Complexity: " + complexity);

        System.out.println("\nFirst 10 sorted books:");

        for (int i = 0; i < Math.min(10, sortedBooks.size()); i++) {
            displayBook(sortedBooks.get(i));
        }


        System.out.println("\n===== FINAL PERFORMANCE SUMMARY =====");
        System.out.println("Algorithm: " + algorithmName);
        System.out.println("Total books sorted: " + sortedBooks.size());
        System.out.println("Time Complexity: " + complexity);

        System.out.printf("Execution Time: %.6f ms%n",
                elapsedNanos / 1_000_000.0);

        System.out.printf("Execution Time: %.6f seconds%n",
                elapsedNanos / 1_000_000_000.0);

        System.out.println("=====================================");
    }


    private static boolean isValidPrice(double price) {
        return Double.isFinite(price)
                && price >= 0
                && price <= 100
                && java.math.BigDecimal.valueOf(price)
                .stripTrailingZeros().scale() <= 2;
    }
}
