package com.example.database_connectivity.demo.repository.jdbc;

import com.example.database_connectivity.demo.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class JdbcEmployeeRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;
    public Employee findByNameAndDepartment(String name, String department){
        String sql="SELECT * FROM employee WHERE name=? AND dep=?";
        return jdbcTemplate.queryForObject(sql, new EmployeeMapper(), name, department);
    }
    class EmployeeMapper implements RowMapper<Employee>{

        @Override
        public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
            Employee emp=new Employee();
            emp.setId(rs.getLong("id"));
            emp.setName(rs.getString("name"));
            emp.setDep(rs.getString("dep"));
            return emp;
        }
    }
}


