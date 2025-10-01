package com.job_portal.Entity;

import java.time.LocalDate;

import javax.persistence.*;

@Entity
@Table(name="jobPosts")
public class JobPost {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String jobTitle;
	private String companyName;
	private String jobLocation;
	private String jobType;
	private String jobDescription;
	private String recruiterEmail;
	private LocalDate postDate;
	private LocalDate deadLineDate;
	 
	
	public JobPost(){}
	public JobPost(Long id,String jobTitle,String companyName,String joblocation,String jobType,String jobDescripion,LocalDate postDate,LocalDate deadLineDate,String recruiterEmail)
	{
		this.id=id;
		this.jobTitle=jobTitle;
		this.companyName=companyName;
		this.jobLocation=joblocation;
		this.jobType=jobType;
		this.jobDescription=jobDescripion;
		this.deadLineDate=deadLineDate;
		this.postDate=postDate;
		this.recruiterEmail=recruiterEmail;
		
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getJobTitle() {
		return jobTitle;
	}
	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getJobLocation() {
		return jobLocation;
	}
	public void setJobLocation(String jobLocation) {
		this.jobLocation = jobLocation;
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
	public String getRecruiterEmail() {
		return recruiterEmail;
	}
	public void setRecruiterEmail(String recruiterEmail) {
		this.recruiterEmail = recruiterEmail;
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
	
	
	
	
	


