package com.example.database_connectivity.demo.repository.hibernate;

import com.example.database_connectivity.demo.entity.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class HibernateEmployeeRepository {
    @Autowired
    private SessionFactory sessionFactory;

    public Employee findByNameAndDepartment(String name, String department){
        try(Session session=sessionFactory.openSession()){
            String hql="FROM Employee WHERE name= :name AND dep= :department";
            return session.createQuery(hql, Employee.class)
                    .setParameter("name", name)
                    .setParameter("department", department)
                    .uniqueResult();
        }
    }

}
