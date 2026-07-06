package com.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Entity.Employee;
@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
	
	//derived methods for serach operation
	
	//firstname,lastname,dept,designation
	public List<Employee> findByFirstname(String firstname);
public List<Employee> findByLastname(String lastname);
public List<Employee> findByDepartment(String department);
public List<Employee> findByDesignation(String designation);

}
