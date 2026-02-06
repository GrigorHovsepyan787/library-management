package org.example.librarymanagement.service;

import org.example.librarymanagement.model.Book;
import org.example.librarymanagement.model.Category;

import java.util.List;

public interface BookService {
    List<Book> findAll();

    Book save(Book book);

    Book findById(Integer id);

    void deleteById(Integer id);

    List<Book> findByCategory(Category category);
}
