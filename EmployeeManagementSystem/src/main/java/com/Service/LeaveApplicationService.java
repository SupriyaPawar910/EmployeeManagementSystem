package com.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Entity.LeaveApplication;
import com.Repository.LeaveApplicationRepository;

@Service
public class LeaveApplicationService {
	@Autowired
	LeaveApplicationRepository lresp;
	public String applyforleave(LeaveApplication l) {

		lresp.save(l);
		return "Leave application submitted successfully";
	}
	//find all leaves for admin
	
	public List<LeaveApplication> findallleaves(){
		return lresp.findAll();
	}
	//cancel leave
	
	public String cancelleave(int leaveid) {
		LeaveApplication existingleave=lresp.findById(leaveid).orElse(null);
		if(existingleave==null) {
			return "No matching record found for given leaveid";
		}
		else {
			lresp.deleteById(leaveid);
			return "Leave cancelled successfully";
		}
		
	}
	//update leave
	public String updateleave(int leaveid,LeaveApplication newleave) {
		LeaveApplication existingleave=lresp.findById(leaveid).orElse(null);
		if(existingleave==null) {
			return "No matching record found for given leaaveid";
		}
		if(newleave.getFromdate()==null && newleave.getTodate()==null && newleave.getReason()==null ) {
			return "No new data provided for updation";
		}
		if(newleave.getReason()!=null) {
			existingleave.setReason(newleave.getReason());
		}
		if(newleave.getFromdate()!=null) {
			existingleave.setFromdate(newleave.getFromdate());
		}
		if(newleave.getTodate()!=null) {
			existingleave.setTodate(newleave.getTodate());
		}
		lresp.save(existingleave);
		return "Leave updated successfully";
	}

	public List<LeaveApplication>findleavesbyempid(int empid){
	return lresp.findleavesbyempid(empid);
	}
	public String updateleavestatus(int leaveid,String status) {
		LeaveApplication existingleave=lresp.findById(leaveid).orElse(null);
		if(existingleave!=null) {
			existingleave.setStatus(status);
			lresp.save(existingleave);
			return "Leave is "+status;
		}
		else {
			return "No matching record for leaveid";
		}
		
	}
	
}


