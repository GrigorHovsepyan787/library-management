package org.example.librarymanagement.repository;

import org.example.librarymanagement.model.Book;
import org.example.librarymanagement.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Integer> {
    @Query("SELECT b FROM Book b JOIN b.category ct WHERE ct = :category")
    List<Book> findByCategory(Category category);
}
