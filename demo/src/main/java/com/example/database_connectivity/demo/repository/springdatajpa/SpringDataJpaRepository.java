package com.example.database_connectivity.demo.repository.springdatajpa;

import com.example.database_connectivity.demo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataJpaRepository extends JpaRepository<Employee, Long> {
    //Derived Query in Spring Data JPA
    Employee findByNameAndDepartment(String name, String department);
}
