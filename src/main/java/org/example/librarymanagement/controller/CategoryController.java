package org.example.librarymanagement.controller;


import lombok.RequiredArgsConstructor;
import org.example.librarymanagement.model.Category;
import org.example.librarymanagement.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping("/categories")
    public String categories(ModelMap modelMap) {
        List<Category> categories = categoryService.findAll();
        modelMap.addAttribute("categories", categories);
        return "categories";
    }

    @GetMapping("/categories/delete")
    public String deleteCategory(@RequestParam("id") Integer id){
        categoryService.deleteById(id);
        return "redirect:/categories";
    }

    @GetMapping("/categories/add")
    public String addCategory(){
        return "addCategoty";
    }

    @PostMapping("/categories/add")
    public String addCategory(@ModelAttribute Category category){
        categoryService.save(category);
        return "redirect:/categories";
    }
}
