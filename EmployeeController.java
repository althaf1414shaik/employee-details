package com.employee.employeedetails.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.employee.employeedetails.entity.EmployeeEntity;
import com.employee.employeedetails.service.EmployeeService;

@RestController
@RestControllerAdvice
public class EmployeeController {
     @Autowired
	 EmployeeService employeeService ;
   
	  
	    @GetMapping("/employeedetails")
	    public List<EmployeeEntity> getAllEmployees()
	    {
		return employeeService.getAllEmployees();
	    }

	    @PostMapping("/saving")
	    private void saveEmployee(@RequestBody EmployeeEntity employeeEntity){
	    	employeeService.Save(employeeEntity);
	    }

	    @DeleteMapping("/delete/{id}")
	    private void deleteEmployee(@PathVariable("id")int id){
	    	employeeService.delete(id);
	    }
//	    	 @DeleteMapping("/delete/{employeeName}")
//	 	    private void deleteEmployee1(@PathVariable("employeeName")String employeeName){
//	 	    	employeeService.delete(employeeName);
//	    }
	    @GetMapping("/getemployeeid/{id}")
	    private EmployeeEntity getAccount(@PathVariable("id")int id){
	    return employeeService.getByEmployeeId(id);
	    }
	    @GetMapping("/getemployeename/{employeeName}")
	    private EmployeeEntity getAccount1(@PathVariable("employeeName")String employeeName){
	    return employeeService.getemployeename(employeeName);
	    }
	    
	    @PutMapping("/update/{id}")
	    private EmployeeEntity updateEmployee(@PathVariable("id")int id,@RequestBody EmployeeEntity employeeEntity)
	    {
	    	return employeeService.updateEmployee(employeeEntity, id);
	    }
	    
	   
}
