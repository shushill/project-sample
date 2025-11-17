package com.sushil.project.service;

import com.sushil.project.model.CategoryEntity;

import java.util.List;

public interface CategoryService {

    CategoryEntity addCategory(CategoryEntity categoryEntity);

    List<CategoryEntity> getAllCategory();
}
