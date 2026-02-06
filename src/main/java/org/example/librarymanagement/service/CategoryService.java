package org.example.librarymanagement.service;

import org.example.librarymanagement.model.Category;

import java.util.List;

public interface CategoryService {

    List<Category> findAll();

    Category save(Category category);

    Category findById(Integer id);

    void deleteById(Integer id);
}
