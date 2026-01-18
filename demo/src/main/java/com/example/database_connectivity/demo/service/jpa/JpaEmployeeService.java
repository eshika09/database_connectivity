package com.example.database_connectivity.demo.service.jpa;

import com.example.database_connectivity.demo.entity.Employee;
import com.example.database_connectivity.demo.repository.jpa.JpaEmployeeRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JpaEmployeeService {
    @Autowired
    private JpaEmployeeRepository jpaEmployeeRepository;
    public Employee findByNameAndDepartment(String name, String department){
        return jpaEmployeeRepository.findByNameAndDepartment(name, department);
    }
}
