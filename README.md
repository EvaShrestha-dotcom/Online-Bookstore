# Online Bookstore 

## Project Description

This project is an online bookstore developed using Java that allows users to add new books, modify existing records, search for books, and sort books by price. The system contains approximately 271,000 book records. The main objective of this project is to understand how different algorithms and data structures affect the performance of an application when working with large datasets.

## Team Members

- Eva Shrestha
- Nirjala Bhandari

## Technologies and Dependencies

- Java (JDK 22)
- IntelliJ IDEA
- Apache Commons CSV 1.14.1
- Apache Commons IO 2.22.0
- Apache Commons Codec 1.23.0
- CSV files for persistent data storage

## Features

- Add new books
- Modify existing book records
- Search books by ISBN
- Search books by title
- Sort books by price
- Compare algorithm execution times
- Permanently save added and modified records

## Data Structures

- **ArrayList:** Stores and manages book records.
- **HashMap:** Stores ISBNs as keys and book objects as values for efficient searching.
- **Arrays:** Used in Counting Sort to count price occurrences and store sorted results.

## Algorithms Implemented

### Searching Algorithms

| Algorithm | Time Complexity |
|---|---|
| Linear Search | O(n) |
| Binary Search | O(log n) |
| Hash Search | Average O(1) |

- Linear Search checks book records sequentially.
- Binary Search repeatedly divides the sorted search range in half.
- Hash Search retrieves books using ISBN keys.

### Sorting Algorithms

| Algorithm | Time Complexity |
|---|---|
| Counting Sort | O(n + k) |
| Merge Sort | O(n log n) |
| Bubble Sort | O(n²) |

- Counting Sort counts price occurrences to arrange books in order.
- Merge Sort divides the dataset into smaller groups and merges them in sorted order.
- Bubble Sort compares and swaps adjacent books based on their prices.

## Dataset

The original dataset was obtained from Kaggle's
[Book Recommendation Dataset](https://www.kaggle.com/datasets/arashnic/book-recommendation-dataset).

**Dataset License:** CC0: Public Domain

The original dataset is stored in `data/Books.csv`.

The original dataset was modified by removing unnecessary image URLs and adding randomly generated price, quantity, and category fields.

The modified dataset is stored in `data/books_generated.csv`.

All newly added books and modifications are saved in the generated CSV file.

## How to Run the Program

1. Install Java JDK 22 and IntelliJ IDEA.
2. Clone or download this repository.
3. Open the project in IntelliJ IDEA.
4. Navigate to File > Project Structure.
5. Set the Project SDK to JDK 22.
6. Add the JAR files from the `lib` folder as dependencies if they are not already configured.
7. Ensure `data/books_generated.csv` is available.
8. Open `src/com/bookstore/Main.java`.
9. Set the working directory to the project root.
10. Run the main method.

## Sample Input and Expected Output

### Main Menu

```text
===== ONLINE BOOKSTORE =====
1. Add a new book
2. Modify a book
3. Search by ISBN
4. Search by title
5. Sort books by price
6. Exit
```

### Sample Input

```text
Enter your choice: 3
Enter ISBN: 0195153448
```

### Expected Output

```text
ISBN: 0195153448
Title: Classical Mythology
Author: Mark P. O. Morford
Year: 2002
Publisher: Oxford University Press
Price: $17.68
Quantity: 66
Category: History
```

The program also displays the execution times of all three searching algorithms.

## Performance Evaluation

Execution times were measured using Java's `System.nanoTime()` method and converted into milliseconds.

The sorting algorithms were tested using different dataset sizes to compare their efficiency and scalability.

### Sorting 50,000 Book Records

| Algorithm | Execution Time |
|---|---:|
| Counting Sort | 33.28 ms |
| Merge Sort | 73.08 ms |
| Bubble Sort | 34751.69 ms |

These results represent individual test runs. Execution times may vary depending on the computer and runtime environment.

## Project Report

[View the complete project report] [_CSCI377_Project_Report_.pdf](docs/_CSCI377_Project_Report_.pdf)
