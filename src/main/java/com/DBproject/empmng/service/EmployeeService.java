package com.DBproject.empmng.service;

import java.util.List;


import org.springframework.stereotype.Service;

import com.DBproject.empmng.entity.Employee;
import com.DBproject.empmng.repository.EmployeeRepo;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class EmployeeService {

    private final EmployeeRepo employeeRepo;

    public Employee addEmployee(Employee employee){
        return employeeRepo.save(employee);
    }

    public List<Employee> getallEmployees(){
        return employeeRepo.findAll();
    }

    public Employee getEmployeeById(int id){
        return employeeRepo.findById(id)
               .orElseThrow(()-> new RuntimeException("Employee not found: "+id));
    }

    public Employee updateEmployee(int id,Employee updated){
        Employee existing=getEmployeeById(id);
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setDept(updated.getDept());
        existing.setSalary(updated.getSalary());
        return employeeRepo.save(existing);
    }

    public void deleteEmployee(int id){
        employeeRepo.deleteById(id);
    }





}
