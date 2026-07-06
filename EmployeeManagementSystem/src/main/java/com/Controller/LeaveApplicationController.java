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

import com.Entity.LeaveApplication;
import com.Service.LeaveApplicationService;

@RestController
@CrossOrigin
public class LeaveApplicationController {
	@Autowired
	LeaveApplicationService lserv;
	@PostMapping("/applyleave")
	public String applyforleave(@RequestBody LeaveApplication l) {
		return lserv.applyforleave(l);
	}
	@GetMapping("/findallleaves")
	public List<LeaveApplication> findallleaves(){
		return lserv.findallleaves();
	}
	@DeleteMapping("/cancelleave")
	public String cancelleave(@RequestParam int leaveid) {
		return lserv.cancelleave(leaveid);
	}
	@PutMapping("/updateleave")
	public String updateleave(@RequestParam int leaveid,@RequestBody LeaveApplication newleave) {
		return lserv.updateleave(leaveid, newleave);
	}
	@GetMapping("/findleavesbyempid")
	public List<LeaveApplication> findleavesbyempid(@RequestParam int empid){
		return lserv.findleavesbyempid(empid);
	}
	
	@PutMapping("/updatestatus")
	public String updateleavestatus(@RequestParam int leaveid,@RequestParam String status ) {
		return lserv.updateleavestatus(leaveid, status);
	}
	

}
