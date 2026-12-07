
package com.bookstore.repository;

import com.bookstore.model.Book;
import org.apache.commons.csv.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class BookRepository {

    private final Path filePath = Paths.get("data", "books_generated.csv");

    public List<Book> loadBooks() throws IOException {

        List<Book> books = new ArrayList<>();

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .get();

        try (
                Reader reader = Files.newBufferedReader(
                        filePath, StandardCharsets.UTF_8);
                CSVParser parser = format.parse(reader)
        ) {
            for (CSVRecord record : parser) {

                if (!record.get("Quantity").matches("\\d+")) {
                    System.out.println("Invalid record number: "
                            + record.getRecordNumber());

                    System.out.println("Invalid record: " + record);

                    throw new IOException("Invalid quantity found");
                }

                Book book = new Book(
                        record.get("ISBN"),
                        record.get("Book-Title"),
                        record.get("Book-Author"),
                        record.get("Year-Of-Publication"),
                        record.get("Publisher"),
                        record.get("Image-URL-S"),
                        Double.parseDouble(record.get("Price")),
                        Integer.parseInt(record.get("Quantity")),
                        record.get("Category")
                );

                books.add(book);
            }
        }

        return books;
    }

    public void saveBooks(List<Book> books) throws IOException {

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader(
                        "ISBN",
                        "Book-Title",
                        "Book-Author",
                        "Year-Of-Publication",
                        "Publisher",
                        "Image-URL-S",
                        "Price",
                        "Quantity",
                        "Category"
                )
                .get();

        Path tempFile = filePath.resolveSibling("books_temp.csv");

        try (
                BufferedWriter writer = Files.newBufferedWriter(
                        tempFile, StandardCharsets.UTF_8);
                CSVPrinter printer = new CSVPrinter(writer, format)
        ) {
            for (Book book : books) {

                printer.printRecord(
                        book.getIsbn(),
                        book.getTitle(),
                        book.getAuthor(),
                        book.getPublicationYear(),
                        book.getPublisher(),
                        book.getImageUrl(),
                        book.getPrice(),
                        book.getQuantity(),
                        book.getCategory()
                );
            }
        }

        Files.move(tempFile, filePath,
                StandardCopyOption.REPLACE_EXISTING);
    }
}
