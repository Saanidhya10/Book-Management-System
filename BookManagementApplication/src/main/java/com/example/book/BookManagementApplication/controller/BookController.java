package com.example.book.BookManagementApplication.controller;

import com.example.book.BookManagementApplication.entity.Book;
import org.springframework.web.bind.annotation.PathVariable;
import com.example.book.BookManagementApplication.service.BookService;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/book/v1")
public class BookController {

    private final BookService bookservice;

    @Autowired
    public BookController(BookService bookservice) {
        this.bookservice = bookservice;
    }

    @PostMapping("/addBook")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        Book savedBook = bookservice.addBook(book);
        return ResponseEntity.ok(savedBook);
    }

    @GetMapping("/getBook")
    public ResponseEntity<Book> getBookByName(
            @RequestParam String bookName) {

        final Book bookByName = bookservice.getBookByName(bookName);

        return ResponseEntity.ok(bookByName);
    }

    @PutMapping("/updateBook")
    public ResponseEntity<Book> updateBook(@RequestBody Book book) {
        Book updatedBook = bookservice.updateBook(book);
        return ResponseEntity.ok(updatedBook);
    }
    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<Book> deleteBook(@PathVariable("id") Integer id) {
        bookservice.deleteBook(id);
        return ResponseEntity.ok().build();
    }
    @GetMapping("/getBooksByGenre")
    public ResponseEntity<List<Book>> getBooksByGenre(
            @RequestParam String genre,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(required = false) String author) {

        List<Book> books = bookservice.getBooksByGenre(genre, limit, author);

        return ResponseEntity.ok(books);
    }
}


