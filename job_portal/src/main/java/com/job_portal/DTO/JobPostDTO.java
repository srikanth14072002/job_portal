package com.job_portal.DTO;

import java.time.LocalDate;

public class JobPostDTO {
	public Long id;
	public String recruiterEmail;
	public String companyName;
	public String jobTitle;
	public String jobType;
	public String jobDescription;
	public String jobLoction;
	public LocalDate postDate;
	public LocalDate deadLineDate;
	
	
	public JobPostDTO() {

}
	public JobPostDTO(Long id,String recruiterEmail, String companyName,String jobTitle,String jobType,String jobDescription,String jobLocation,LocalDate postDate,LocalDate deadLineDate)
	
	
	{
		this.id=id;
		this.recruiterEmail=recruiterEmail;
		this.companyName=companyName;
		this.jobTitle=jobTitle;
		this.jobType=jobType;
		this.jobDescription=jobDescription;
		this.jobLoction=jobLocation;
		this.postDate=postDate;
		this.deadLineDate=deadLineDate;
		
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getRecruiterEmail() {
		return recruiterEmail;
	}
	public void setRecruiterEmail(String recruiterEmail) {
		this.recruiterEmail = recruiterEmail;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getJobTitle() {
		return jobTitle;
	}
	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}
	public String getJobType() {
		return jobType;
	}
	public void setJobType(String jobType) {
		this.jobType = jobType;
	}
	public String getJobDescription() {
		return jobDescription;
	}
	public void setJobDescription(String jobDescription) {
		this.jobDescription = jobDescription;
	}
	public String getJobLoction() {
		return jobLoction;
	}
	public void setJobLoction(String jobLoction) {
		this.jobLoction = jobLoction;
	}
	public LocalDate getPostDate() {
		return postDate;
	}
	public void setPostDate(LocalDate postDate) {
		this.postDate = postDate;
	}
	public LocalDate getDeadLineDate() {
		return deadLineDate;
	}
	public void setDeadLineDate(LocalDate deadLineDate) {
		this.deadLineDate = deadLineDate;
	}
	
	}
