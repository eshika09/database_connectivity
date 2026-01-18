package com.example.database_connectivity.demo.controller;

import com.example.database_connectivity.demo.entity.Employee;
import com.example.database_connectivity.demo.service.hibernate.HibernateEmployeeService;
import com.example.database_connectivity.demo.service.jdbc.JdbcEmployeeService;
import com.example.database_connectivity.demo.service.jpa.JpaEmployeeService;
import com.example.database_connectivity.demo.service.springdatajpa.SpringdatajpaEmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/controller")
public class EmployeeController {
    @Autowired
    private JdbcEmployeeService jdbcEmployeeService;
    @Autowired
    private HibernateEmployeeService hibernateEmployeeService;
    @Autowired
    private JpaEmployeeService jpaEmployeeService;
    @Autowired
    private SpringdatajpaEmployeeService springdatajpaEmployeeService;
    @GetMapping("/jdbc")
    public Employee getEmployeeViaJdbc(@RequestParam String name, @RequestParam String department){
        return jdbcEmployeeService.findByNameAndDepartment(name, department);
    }
    @GetMapping("/hibernate")
    public Employee getEmployeeViaHibernate(@RequestParam String name, @RequestParam String department){
        return hibernateEmployeeService.findByNameAndDepartment(name, department);
    }
    @GetMapping("/jpa")
    public Employee getEmployeeViaJpa(@RequestParam String name, @RequestParam String department){
        return jpaEmployeeService.findByNameAndDepartment(name, department);
    }
    @GetMapping("/spring-data-jpa")
    public Employee getEmployeeViaSpringDataJpa(@RequestParam String name, @RequestParam String department){
        return springdatajpaEmployeeService.findByNameAndDepartment(name, department);
    }
}