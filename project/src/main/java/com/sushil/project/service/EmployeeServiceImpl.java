package com.sushil.project.service;

import com.sushil.project.model.EmployeeEntity;
import com.sushil.project.model.CategoryEntity;
import com.sushil.project.repository.EmployeeRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;


@Service
class EmployeeServiceImpl implements EmployeeService {


    private EmployeeRepo employeeRepo;

    public EmployeeServiceImpl(EmployeeRepo employeeRepo){
        this.employeeRepo = employeeRepo;
    }





}
