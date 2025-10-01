package com.job_portal.DTO;

import com.job_portal.Enum.Status;

public class ApplicationResponseDTO {

	public Long id;
	public Long jobId;
	public String employeeEmail;
	public String recruiterEmail;
	public Status status;
	public String resumeURL;
	
	public ApplicationResponseDTO() {
		
	}
	public ApplicationResponseDTO(Long id, Long jobId,String employeeEmail,String recruiterEmail,Status status,String resumeURL)
	{
		this.id=id;
		this.jobId=jobId;
		this.employeeEmail=employeeEmail;
		this.status=status;
		this.recruiterEmail=recruiterEmail;
		this.resumeURL=resumeURL;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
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
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	public String getRecruiterEmail() {
		return recruiterEmail;
	}
	public void setRecruiterEmail(String recruiterEmail) {
		this.recruiterEmail = recruiterEmail;
	}
	public String getResumeURL() {
		return resumeURL;
	}
	public void setResumeURL(String resumeURL) {
		this.resumeURL = resumeURL;
	}
	
	
}
