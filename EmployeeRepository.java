package com.employee.employeedetails.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.employee.employeedetails.entity.EmployeeEntity;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Integer>{

    Optional<EmployeeEntity> findByEmployeename(String employeeName);
    
    @Query("SELECT e FROM EmployeeEntity e")
	Optional<List<EmployeeEntity>> getAllEmployees();



     
	


}
