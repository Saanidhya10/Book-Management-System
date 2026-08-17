package com.example.book.BookManagementApplication.service;

import com.example.book.BookManagementApplication.entity.Book;
import com.example.book.BookManagementApplication.repository.BookRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {
    @Autowired
    BookRepository bookRepository;

    public com.example.book.BookManagementApplication.entity.Book addBook(Book book) {
        return bookRepository.save(book);
    }

    public Book getBookByName(String name) {
        return bookRepository.findBookByTitle(name);
    }

    public Book updateBook(Book book){
        return bookRepository.save(book);
    }

    public void deleteBook(Integer id) {
        bookRepository.deleteById(id);
    }
    public List<Book> getBooksByGenre(String genre, int limit, String author) {

        Pageable pageable = PageRequest.of(0, limit);

        if (author != null && !author.isEmpty()) {
            return bookRepository.findByGenreAndAuthor(genre, author, pageable);
        }

        return bookRepository.findByGenre(genre, pageable);
    }
}