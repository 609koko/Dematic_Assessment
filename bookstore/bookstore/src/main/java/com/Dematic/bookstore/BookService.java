package com.Dematic.bookstore;
import java.util.*;

public class BookService {



// This class handles all logic (like a mini database)


    // HashMap acts as an in-memory database
    // Key = barcode, Value = Book
    private Map<String, Book> books = new HashMap<>();

    // Add a book
    public void addBook(Book book) {
        books.put(book.getBarcode(), book);
    }

    // Get a book by barcode
    public Book getBook(String barcode) {
        return books.get(barcode);
    }

    // Update a book
    public void updateBook(String barcode, Book updatedBook) {
        books.put(barcode, updatedBook);
    }

    // Calculate total price
    public double calculateTotalPrice(String barcode) {
        Book book = books.get(barcode);

        if (book == null) {
            return 0;
        }
        //if  book is Antique
        if (book instanceof AntiqueBook){
            AntiqueBook antique = (AntiqueBook) book;
            int currentYear = java.time.Year.now().getValue();

            return antique.getQuantity() * antique.getPrice() *
            (currentYear - antique.getReleaseYear()) / 10.0;
        }
        // If book is ScienceJournal
    if (book instanceof ScienceJournal) {

        ScienceJournal journal = (ScienceJournal) book;
        return journal.getQuantity() * journal.getPrice() *
               journal.getScienceIndex();
    }
    // Normal book

        return book.getQuantity() * book.getPrice();
    }

    // Get all books
    public Collection<Book> getAllBooks() {
        return books.values();
    }

    public Collection<Book> searchBooks(String name, String author) {

    List<Book> results = new ArrayList<>();

    // Loop through all books
    for (Book book : books.values()) {

        boolean matches = true;

        // Check name (if provided)
        if (name != null && !book.getName().toLowerCase().contains(name.toLowerCase())) {
            matches = false;
        }

        // Check author (if provided)
        if (author != null && !book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
            matches = false;
        }

        // If all conditions match, add to results
        if (matches) {
            results.add(book);
        }
    }

    return results;
}

    
}
