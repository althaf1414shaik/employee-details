package com.employee.employeedetails.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.employeedetails.entity.EmployeeEntity;
import com.employee.employeedetails.repository.EmployeeRepository;
@Service
public class EmployeeService {

	@Autowired
	EmployeeRepository employeeRepository;
	
	  public List<EmployeeEntity> getAllEmployees() {
	    	//List<EmployeeEntity> employeeEntityList =
		  return	(List<EmployeeEntity>) employeeRepository.findAll();
	        // return employeeEntityList;
	    }

	public void Save(EmployeeEntity employeeEntity) {
		employeeRepository.save(employeeEntity);
	}

	public void delete(int id) {
		employeeRepository.deleteById(id);
	}
//	public void delete(String employeeName) {
//		employeeRepository.delete(employeeName);
//	}
	
	public EmployeeEntity getByEmployeeId(int id) {
		EmployeeEntity employeeEntity = null;
		 Optional<EmployeeEntity> optional = employeeRepository.findById(id);
		if(optional.isPresent())
		{
			 employeeEntity = optional.get();
		}
		else {
			System.out.println("object is not present");
		}
		return employeeEntity;
		// return employeeRepository.findById(id).get();
	}
	public EmployeeEntity getemployeename(String employeeName) {
//		List<EmployeeEntity> employee 		
	//return employeeRepository.findByEmployeename(employeeName);
		EmployeeEntity employeeEntity = null;
		 Optional<EmployeeEntity> findByEmployeename = employeeRepository.findByEmployeename(employeeName);
		 
		 if(findByEmployeename.isPresent()) {
			  employeeEntity = findByEmployeename.get();
		 }
		 else {
				System.out.println("object is not present");
			}
		 return employeeEntity;
	}
	
	public EmployeeEntity updateEmployee(EmployeeEntity employeeEntity, int id)
	{
		 EmployeeEntity employeeEntity2 = employeeRepository.findById(id).get();
		 employeeEntity2.setEmployeedepartment(employeeEntity.getEmployeedepartment());
//		 employeeEntity2.setEmployeesurname(employeeEntity.getEmployeesurname());
		 employeeEntity2.setBalance(employeeEntity.getBalance());
//		 employeeEntity2.setCreateddate(employeeEntity2.getCreateddate());
//		 employeeEntity2.setEmployeename(employeeEntity2.getEmployeename());
//		 employeeEntity2.setModifyDate(employeeEntity2.getModifyDate());
		 EmployeeEntity save = employeeRepository.save(employeeEntity2);
		 return save;
	}
  
	
}
