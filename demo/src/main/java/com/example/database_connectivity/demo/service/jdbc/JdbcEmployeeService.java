package com.example.database_connectivity.demo.service.jdbc;

import com.example.database_connectivity.demo.entity.Employee;
import com.example.database_connectivity.demo.repository.jdbc.JdbcEmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JdbcEmployeeService {
    @Autowired
    private JdbcEmployeeRepository jdbcEmployeeRepository;
    public Employee findByNameAndDepartment(String name, String department){
        return jdbcEmployeeRepository.findByNameAndDepartment(name, department);
    }
}
