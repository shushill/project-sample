package com.sushil.project.service;

import com.sushil.project.model.CategoryEntity;
import com.sushil.project.repository.CategoryRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService{


    private CategoryRepo categoryRepo;

    public CategoryServiceImpl(CategoryRepo categoryRepo){
        this.categoryRepo = categoryRepo;
    }

    @Override
    public CategoryEntity addCategory(CategoryEntity categoryEntity) {

        Optional<CategoryEntity> object = categoryRepo.findByGenre(categoryEntity.getGenre());
        if(!object.isPresent()){
            CategoryEntity newCategoryEntity = new CategoryEntity();
            newCategoryEntity.setGenre(categoryEntity.getGenre());
            return categoryRepo.save(newCategoryEntity);
        }else {
            return object.get();
        }
    }

    @Override
    public List<CategoryEntity> getAllCategory(){
        return categoryRepo.findAll();
    }

}
