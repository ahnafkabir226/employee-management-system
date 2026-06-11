package com.DBproject.empmng.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.DBproject.empmng.entity.Employee;


public interface EmployeeRepo extends JpaRepository<Employee, Integer> {

}
