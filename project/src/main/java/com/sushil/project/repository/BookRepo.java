package com.sushil.project.repository;

import com.sushil.project.model.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepo extends JpaRepository<EmployeeEntity, Long> {


  // List<EmployeeEntity> findByAuthor(String author);
   // List<BookEntity> findByCategory(CategoryEntity categoryEntity);
}
