package com.job_portal.DTO;

import com.job_portal.Entity.User;

public class EmployeeDTO {
	
	public Long id;
	public String name;
	public String email;
	public String phoneno;
	public String qulification;
	public String resumeURL;
	public User user;
	public EmployeeDTO( ){
		
		
	}
	public EmployeeDTO(Long id,String name,String email,String phoneno,String qulification,String resumURL ) {
		
		this.id=id;
		this.name=name;
		this.email=email;
		this.phoneno=phoneno;
		this.qulification=qulification;
		this.resumeURL=resumURL;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhoneno() {
		return phoneno;
	}
	public void setPhoneno(String phoneno) {
		this.phoneno = phoneno;
	}
	public String getQulification() {
		return qulification;
	}
	public void setQulification(String qulification) {
		this.qulification = qulification;
	}
	public String getResumeURL() {
		return resumeURL;
	}
	public void setResumeURL(String resumeURL) {
		this.resumeURL = resumeURL;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	

}
