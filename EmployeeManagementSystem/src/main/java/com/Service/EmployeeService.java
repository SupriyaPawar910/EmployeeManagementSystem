package com.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Entity.Employee;
import com.Repository.EmployeeRepository;

@Service
public class EmployeeService {
	@Autowired
	EmployeeRepository eresp;
	
	//method to add single record
	 public String addemp(Employee e) {
		 eresp.save(e);
		 return "Employee record added";
	 }
//find all records from table findall()
	 
	 public List<Employee> findallemp(){
		 return eresp.findAll();
	 }
	 //find employee by empid
	 
	 public Employee findbyempid(int empid) {
		 return eresp.findById(empid).orElse(null);
	 }
	 
	 //delete employee by empid
	 
	 public String deleteemp(int empid) {
		 Employee existingemp=eresp.findById(empid).orElse(null);
		 if(existingemp==null) {
			 return "No matching record found for given empid";
		 }
		 else {
			 eresp.deleteById(empid);
			 return "Employee record deleted";
		 }
		 
	 }
	 
	 //updated emp by empid
	 
	 public String updateemp(int empid,Employee newemp) {
		 Employee existingemp=eresp.findById(empid).orElse(null);
		 if(existingemp==null) {
			 return "No matching record found for given empid";
		 }
		 
		 if(newemp.getFirstname()==null
				 &&newemp.getLastname()==null
				 &&newemp.getAddress()==null
				 && newemp.getExp()==0
				 &&newemp.getMiddlename()==null
				 &&newemp.getAdharno()==0
				 &&newemp.getGender()==null
				 &&newemp.getContactno()==0
				 &&newemp.getEmail()==null
				 &&newemp.getDob()==null
				 &&newemp.getPanno()==null
				 &&newemp.getProfile()==null
				 &&newemp.getDepartment()==null
				 &&newemp.getDesignation()==null
				 &&newemp.getWorklocation()==null
				 &&newemp.getSalary()==0
				 &&newemp.getStatus()==null
				 &&newemp.getReportingmanager()==null
				 &&newemp.getJoiningdate()==null ) {
			 return "No new data provided for updation";
		 }
		 if(newemp.getFirstname()!=null) {
			 existingemp.setFirstname(newemp.getFirstname());
		 }
		 if(newemp.getMiddlename()!=null) {
			 existingemp.setMiddlename(newemp.getMiddlename());
			 
		 }
		 if(newemp.getLastname()!=null) {
			 existingemp.setLastname(newemp.getLastname());
		 }
		 if(newemp.getAddress()!=null) {
			 existingemp.setAddress(newemp.getAddress());
		 }
		 if(newemp.getExp()!=0) {
			 existingemp.setExp(newemp.getExp());
		 }
		 
		 if(newemp.getAdharno()!=0) {
			 existingemp.setAdharno(newemp.getAdharno());
		 }
		 if(newemp.getGender()!=null) {
			 existingemp.setGender(newemp.getGender());
		 }
		 if(newemp.getPanno()!=null) {
			 existingemp.setPanno(newemp.getPanno());
		 }
		 if(newemp.getContactno()!=0) {
			 existingemp.setContactno(newemp.getContactno());
		 }
		 if(newemp.getProfile()!=null) {
			 existingemp.setProfile(newemp.getProfile());
		 }
		 if(newemp.getEmail()!=null) {
			 existingemp.setEmail(newemp.getEmail());
		 }
		 if(newemp.getDob()!=null) {
			 existingemp.setDob(newemp.getDob());
		 }
		 if(newemp.getDepartment()!=null) {
			 existingemp.setDepartment(newemp.getDepartment());
		 }
		 if(newemp.getDesignation()!=null) {
			 existingemp.setDesignation(newemp.getDesignation());
		 }
		 if(newemp.getWorklocation()!=null) {
			 existingemp.setWorklocation(newemp.getWorklocation());
		 }
		 if(newemp.getStatus()!=null) {
			 existingemp.setStatus(newemp.getStatus());
		 }
		 if(newemp.getSalary()!=0.0) {
			 existingemp.setSalary(newemp.getSalary());
		 }
		 if(newemp.getReportingmanager()!=null) {
			 existingemp.setReportingmanager(newemp.getReportingmanager());
		 }
		 if(newemp.getJoiningdate()!=null) {
			 existingemp.setJoiningdate(newemp.getJoiningdate());
		 }
		 eresp.save(existingemp);
	 
		 return "Employee record updated";
		 
		 
	 }
	 public List<Employee>findbyfirstname(String firstname){
		 return eresp.findByFirstname(firstname);
	 }
	 public List<Employee>findbylastname(String lastname){
		 return eresp.findByLastname(lastname);
	 }
	 public List<Employee>findbydept(String dept){
		 return eresp.findByDepartment(dept);
	 }
	 public List<Employee>findbydesignation(String design){
		 return eresp.findByDesignation(design);
	 }
	 


}
