package com.job_portal.DTO;

public class ApplicationRequestDTO 
{
public Long jobId;
public String employeeEmail;


public ApplicationRequestDTO() {
	
}
public ApplicationRequestDTO(Long jobId, String emloyeeEmail)
{
this.jobId=jobId;
this.employeeEmail=emloyeeEmail;
}
public Long getJobId() {
	return jobId;
}
public void setJobId(Long jobId) {
	this.jobId = jobId;
}
public String getEmployeeEmail() {
	return employeeEmail;
}
public void setEmployeeEmail(String employeeEmail) {
	this.employeeEmail = employeeEmail;
}

}
