package com.example.database_connectivity.demo.service.hibernate;

import com.example.database_connectivity.demo.entity.Employee;
import com.example.database_connectivity.demo.repository.hibernate.HibernateEmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HibernateEmployeeService {
    @Autowired
    private HibernateEmployeeRepository hibernateEmployeeRepository;
    public Employee findByNameAndDepartment(String name, String department){
        return hibernateEmployeeRepository.findByNameAndDepartment(name, department);
    }
}
