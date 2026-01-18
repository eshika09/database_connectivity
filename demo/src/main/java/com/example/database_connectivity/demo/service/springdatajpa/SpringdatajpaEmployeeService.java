package com.example.database_connectivity.demo.service.springdatajpa;

import com.example.database_connectivity.demo.entity.Employee;
import com.example.database_connectivity.demo.repository.springdatajpa.SpringDataJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SpringdatajpaEmployeeService {
    @Autowired
    private SpringDataJpaRepository springDataJpaRepository;
    public Employee findByNameAndDepartment(String name, String department){
        return springDataJpaRepository.findByNameAndDepartment(name, department);
    }
}
