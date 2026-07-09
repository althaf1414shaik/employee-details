package com.employee.employeedetails.entity;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "EMPLOYEE_DETAILS")
public class EmployeeEntity {
	
		@Id
		@Column(name  = "employee_id")
		private int employeeid;
		@Column(name  = "employee_name")
		private String employeename;
		@Column(name  = "employee_surname")
		private String employeesurname;
		@Column(name  = "employee_department")
		private String employeedepartment;
		@Column(name  = "created_date")
		private Date createddate;
		@Column(name = "modify_Date")
		private Date modifyDate;
		@Column(name  = "balance")
		private int balance;
		public int getEmployeeid() {
			return employeeid;
		}
		public void setEmployeeid(int employeeid) {
			this.employeeid = employeeid;
		}
		public String getEmployeename() {
			return employeename;
		}
		public void setEmployeename(String employeename) {
			this.employeename = employeename;
		}
		public String getEmployeesurname() {
			return employeesurname;
		}
		public void setEmployeesurname(String employeesurname) {
			this.employeesurname = employeesurname;
		}
		public String getEmployeedepartment() {
			return employeedepartment;
		}
		public void setEmployeedepartment(String employeedepartment) {
			this.employeedepartment = employeedepartment;
		}
		public Date getCreateddate() {
			return createddate;
		}
		public void setCreateddate(Date createddate) {
			this.createddate = createddate;
		}
		public Date getModifyDate() {
			return modifyDate;
		}
		public void setModifyDate(Date modifyDate) {
			this.modifyDate = modifyDate;
		}
		public int getBalance() {
			return balance;
		}
		public void setBalance(int balance) {
			this.balance = balance;
		}
		
		
		

}
