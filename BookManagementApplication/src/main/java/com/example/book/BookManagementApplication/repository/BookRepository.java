package com.example.book.BookManagementApplication.repository;

import com.example.book.BookManagementApplication.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Integer> {

    public Book findBookByTitle(String title);


    List<Book> findByGenre(String genre, Pageable pageable);

    List<Book> findByGenreAndAuthor(String genre, String author, Pageable pageable);
}

