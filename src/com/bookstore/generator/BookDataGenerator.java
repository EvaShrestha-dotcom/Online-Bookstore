package com.bookstore.generator;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Random;

public class BookDataGenerator {
    private static final String[] CATEGORIES = {
            "Fiction", "Fantasy", "Romance", "Mystery",
            "Science Fiction", "History", "Biography",
            "Education", "Technology", "Thriller", "Teen & Young Adult",
    };

    public static void main(String[] args) throws IOException{
        Path input = Paths.get("data", "Books.csv");
        Path output = Paths.get("data", "books_generated.csv");

        Random random = new Random();

        System.out.println("Book Data Generator Started!");

        if(Files.exists(input)){
            System.out.println("CSV file found");
        }
        else{
            System.out.println("CSV file not found");
            return;
        }
        System.out.println();

        try (BufferedReader reader = Files.newBufferedReader (input)){
            System.out.println(reader.readLine());
        }
        System.out.println();

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .get();

        CSVFormat outputFormat = CSVFormat.DEFAULT.builder().setHeader(
                "ISBN", "Book-Title", "Book-Author",
                "Year-Of-Publication", "Publisher",
                "Image-URL-S", "Price", "Quantity", "Category"
        ).get();

        try(Reader reader = Files.newBufferedReader(input, StandardCharsets.UTF_8);
            CSVParser parser = format.parse(reader);
            BufferedWriter writer = Files.newBufferedWriter(output, StandardCharsets.UTF_8);
            CSVPrinter printer = new CSVPrinter(writer, outputFormat))
        {
            int count = 0;
            for(CSVRecord record: parser){
                String isbn = record.get("ISBN");
                String title = record.get("Book-Title");
                String author = record.get("Book-Author");

                double price =(500 + random.nextInt(4501))/100.0;
                int quantity = random.nextInt(101);
                String category = CATEGORIES[random.nextInt(CATEGORIES.length)];

                printer.printRecord(
                        isbn,
                        title,
                        author,
                        record.get("Year-Of-Publication"),
                        record.get("Publisher"),
                        record.get("Image-URL-S"),
                        price,
                        quantity,
                        category
                );

                System.out.println("ISBN: "+ isbn);
                System.out.println("Title: "+ title);
                System.out.println("Author: "+ author);
                System.out.printf("Price: $%.2f%n", price);
                System.out.println("Quantity: "+ quantity);
                System.out.println("Category: "+ category);

                System.out.println("-----------------------");

                count++;
                System.out.println(count + " books generated successfully!");

            }
        }
    }
}
