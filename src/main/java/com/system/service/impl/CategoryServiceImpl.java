package com.system.service.impl;

import com.system.model.Category;
import com.system.repository.CategoryRepository;
import com.system.service.CategoryService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class CategoryServiceImpl implements CategoryService {


    private final CategoryRepository categoryRepository;



    @Override
    public Category createCategory(Category category) {
        return categoryRepository.save(category);
    }



}
