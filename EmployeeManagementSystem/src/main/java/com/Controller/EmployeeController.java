package com.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.Employee;
import com.Service.EmployeeService;

@RestController
@CrossOrigin
public class EmployeeController {
	@Autowired
	EmployeeService eserv;
	@PostMapping("/addemp")
	 public String addemp(@RequestBody Employee e) {
		return eserv.addemp(e);
		 
	 }
	@GetMapping("/findallemp")
	public List<Employee> findallemp(){
		return eserv.findallemp();
	}
	@GetMapping("/findempbyid")
	public Employee findempbyid(@RequestParam int empid){
		return eserv.findbyempid(empid);
	}
	@PutMapping("/updateempbyid")
	public String updateempbyid(@RequestParam int empid,@RequestBody Employee e) {
		return eserv.updateemp(empid, e);
	}
	@GetMapping("/findempbyfirstname")
	public List<Employee> findbyfirstname(@RequestParam String firstname){
		return eserv.findbyfirstname(firstname);
	}
	@GetMapping("/findempbylastname")
	public List<Employee>findbylastame(@RequestParam String lastname){
		return eserv.findbylastname(lastname);
	}
	@GetMapping("/findempbydept")
	public List<Employee>findbydept(@RequestParam String dept){
		return eserv.findbydept(dept);
	}
	@GetMapping("/findempbydesign")
	public List<Employee>findbydesignation(@RequestParam String design){
		return eserv.findbydesignation(design);
		
	}
	@DeleteMapping("/deleteempbyid")
	public String deleteempbyid(@RequestParam int empid) {
		return eserv.deleteemp(empid);
	}
	

} 
