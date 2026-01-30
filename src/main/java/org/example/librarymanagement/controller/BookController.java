package org.example.librarymanagement.controller;


import lombok.RequiredArgsConstructor;
import org.example.librarymanagement.model.Book;
import org.example.librarymanagement.model.Category;
import org.example.librarymanagement.repository.BookRepository;
import org.example.librarymanagement.repository.CategoryRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class BookController {
    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;

    @GetMapping("/books")
    public String books(ModelMap modelMap,
                        @RequestParam(value = "categoryId", required = false) Integer categoryId) {
        List<Book> books;
        if (categoryId != null) {
            Category category = categoryRepository.getOne(categoryId);
            books = bookRepository.findByCategory(category);
        } else {
            books = bookRepository.findAll();
        }
        modelMap.addAttribute("categories", categoryRepository.findAll());
        modelMap.addAttribute("books", books);
        return "books";
    }

    @GetMapping("/books/delete")
    public String deleteBook(@RequestParam("id") Integer id) {
        bookRepository.deleteById(id);
        return "redirect:/books";
    }

    @GetMapping("/books/add")
    public String addBook(ModelMap modelMap) {
        modelMap.addAttribute("categories", categoryRepository.findAll());
        return "addBook";
    }

    @PostMapping("/books/add")
    public String addCourse(@ModelAttribute Book book) {
        bookRepository.save(book);
        return "redirect:/books";
    }
}
