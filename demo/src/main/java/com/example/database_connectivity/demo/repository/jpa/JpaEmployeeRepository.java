package com.example.database_connectivity.demo.repository.jpa;

import com.example.database_connectivity.demo.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class JpaEmployeeRepository {
    @PersistenceContext
    private EntityManager em;
    public Employee findByNameAndDepartment(String name, String department){
        String jpql="FROM Employee WHERE name= :name AND dep= :department";
        return em.createQuery(jpql, Employee.class)
                .setParameter("name", name)
                .setParameter("department", department)
                .getSingleResult();
    }
}