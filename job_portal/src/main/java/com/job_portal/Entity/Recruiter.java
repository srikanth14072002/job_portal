package com.job_portal.Entity;

import javax.persistence.*;



@Entity
@Table(name="recruiters")
public class Recruiter 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String recruitersName;
	private String companyName;
	private String recruiterEmail;
	private String recruiterPhone;
	private String designation;
	
	@OneToOne(fetch = FetchType.EAGER)
	@MapsId
	@JoinColumn(name="user_id",nullable = false) 
	private User user;

	public Recruiter() {
		
	}
	public Recruiter( Long id,String recruitersName,String companyName,String recruiterEmail,String recruiterPhone,String designation) {
	
this.id=id;
this.recruitersName=recruitersName;
this.companyName=companyName;
this.recruiterEmail=recruiterEmail;
this.recruiterPhone=recruiterPhone;
this.designation=designation;
}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getRecruitersName() {
		return recruitersName;
	}
	public void setRecruitersName(String recruitersName) {
		this.recruitersName = recruitersName;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getRecruiterEmail() {
		return recruiterEmail;
	}
	public void setRecruiterEmail(String recruiterEmail) {
		this.recruiterEmail = recruiterEmail;
	}
	public String getRecruiterPhone() {
		return recruiterPhone;
	}
	public void setRecruiterPhone(String recruiterPhone) {
		this.recruiterPhone = recruiterPhone;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	
	
}
