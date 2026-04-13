package com.Dematic.bookstore;

import org.springframework.web.bind.annotation.*;
import java.util.Collection;
import java.util.Map;

// This tells Spring this class handles HTTP requests
@RestController

// Base URL: http://localhost:8080/books
@RequestMapping("/books")
public class BookController {

    // Create a service object
    private BookService service = new BookService();

    // POST request to add a book
   /*  @PostMapping
    public String addBook(@RequestBody Book book) {
        service.addBook(book);
        return "Book added";
    } */

        @PostMapping
public String addBook(@RequestBody Map<String, Object> data) {
//Reading raw JSON as a Map
    // Get type (normal / antique / journal)
    String type = (String) data.get("type");

    // Common fields
    String name = (String) data.get("name");
    String author = (String) data.get("author");
    String barcode = (String) data.get("barcode");
    //int quantity = (int) data.get("quantity");
    //double price = (double) data.get("price");
    int quantity = ((Number) data.get("quantity")).intValue();
    double price = ((Number) data.get("price")).doubleValue();

    // -------------------------
    // ANTIQUE BOOK
    // -------------------------
    if ("antique".equalsIgnoreCase(type)) {

        AntiqueBook book = new AntiqueBook();

        book.setName(name);
        book.setAuthor(author);
        book.setBarcode(barcode);
        book.setQuantity(quantity);
        book.setPrice(price);
        int releaseYear = ((Number) data.get("releaseYear")).intValue();

        // Extra field
        book.setReleaseYear(releaseYear);

        service.addBook(book);
        return "Antique book added";
    }

    // -------------------------
    // SCIENCE JOURNAL
    // -------------------------
    if ("journal".equalsIgnoreCase(type)) {

        ScienceJournal book = new ScienceJournal();

        book.setName(name);
        book.setAuthor(author);
        book.setBarcode(barcode);
        book.setQuantity(quantity);
        book.setPrice(price);

        // Extra field
       // int index = (int) data.get("scienceIndex");
       // Journal
        int index = ((Number) data.get("scienceIndex")).intValue();
        book.setScienceIndex(index);
        

        service.addBook(book);
        return "Science journal added";
    }

    // -------------------------
    // NORMAL BOOK
    // -------------------------
    Book book = new Book(name, author, barcode, quantity, price);

    service.addBook(book);
    return "Normal book added";
}

    // GET request to fetch book by barcode
    @GetMapping("/{barcode}")
    public Book getBook(@PathVariable String barcode) {
        return service.getBook(barcode);
    }

    // PUT request to update book
    @PutMapping("/{barcode}")
    public String updateBook(@PathVariable String barcode, @RequestBody Book book) {
        service.updateBook(barcode, book);
        return "Book updated";
    }

    // GET total price
    @GetMapping("/{barcode}/price")
    public double getPrice(@PathVariable String barcode) {
        return service.calculateTotalPrice(barcode);
    }

    // GET all books
    @GetMapping
    public Collection<Book> getAllBooks() {
        return service.getAllBooks();
    }

    // Search books by name and/or author
@GetMapping("/search")
public Collection<Book> searchBooks(
        @RequestParam(required = false) String name, //gets data from URL (optional field)
        @RequestParam(required = false) String author) {

    return service.searchBooks(name, author);
}

    }
