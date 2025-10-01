package com.job_portal.DTO;

import com.job_portal.Enum.Role;

public class AuthResponse 
{
public String token;
public Role role;
public String message;


public AuthResponse(String token,Role role,String message) 
{
	this.token=token;
	this.role=role;
	this.message=message;
}

public String getToken() {
	return token;
}

public void setToken(String token) {
	this.token = token;
}


public Role getRole() {
	return role;
}


public void setRole(Role role) {
	this.role = role;
}


public String getMessage() {
	return message;
}

public void setMessage(String message) {
	this.message = message;
}

}
