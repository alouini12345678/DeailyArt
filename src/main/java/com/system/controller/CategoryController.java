package com.system.controller;


import com.system.model.Category;
import com.system.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<Category> addCategory( @RequestBody Category category) {

        Category createCategory = categoryService.createCategory(category);
        return ResponseEntity.ok(createCategory);
    }

}
