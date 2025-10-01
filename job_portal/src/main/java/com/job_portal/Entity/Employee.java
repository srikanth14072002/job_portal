package com.job_portal.Entity;

import javax.persistence.*;

@Entity
@Table(name="employee")
public class Employee
{


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)

private Long id;
private String name;
private String email;
@Column(unique=true)
private String phoneno;
private String qulification;
private String resumeURL;
@OneToOne(fetch = FetchType.EAGER)
@MapsId
@JoinColumn(name="user_id",nullable = false) 
private User user;
 public Employee() {
	 
 }
 public Employee( Long id, String name,String email,String phoneno,String qulification,String resumeURl)
 {
	 this.id=id;
	 this.name=name;
	 this.email=email;
	 this.phoneno=phoneno;
	 this.qulification=qulification;
	 this.resumeURL=resumeURl;
	 
	 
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
