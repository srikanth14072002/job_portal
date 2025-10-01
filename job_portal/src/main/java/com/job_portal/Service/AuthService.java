package com.job_portal.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.job_portal.DTO.AuthResponse;
import com.job_portal.DTO.LoginRequest;
import com.job_portal.DTO.RegisterRequest;
import com.job_portal.Entity.Admin;
import com.job_portal.Entity.Employee;
import com.job_portal.Entity.Recruiter;
import com.job_portal.Entity.User;
import com.job_portal.Enum.Role;
import com.job_portal.Repository.AdminRepository;
import com.job_portal.Repository.EmployeeRepository;
import com.job_portal.Repository.RecruiterRepository;
import com.job_portal.Repository.UserRepository;
import com.job_portal.Security.JWTUtil;

@Service
public class AuthService
{
	@Autowired
    private UserRepository userRepository;
	@Autowired
	private EmployeeRepository employeeRepository;
	@Autowired 
	private RecruiterRepository recruiterRepository;
	
	@Autowired
	private AdminRepository adminRepository;
	
	@Autowired
	private JWTUtil jwtUtil;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	
	public AuthResponse register(RegisterRequest request)
	{
		User user=new User();
		user.setName(request.name);
		user.setEmail(request.email);
		user .setPassword(request.password);
		user .setRole(request.role);
		
		userRepository.save(user);
		
		if (request.role== Role.EMPLOYEE) {
			 Employee  emp = new Employee();
			 emp.setUser(user);
			 employeeRepository.save(emp);
			
		} else if(request.role== Role.RECRUITER){
			Recruiter recr = new Recruiter();
			recr.setUser(user);
			recruiterRepository.save(recr);
			

		}else if(request.role== Role.ADMIN) {
			Admin admin = new Admin();
			admin.setUser(user);
			adminRepository.save(admin);
			
		}

		
		
		
		
		String token =jwtUtil.generateToken( user.getEmail(),user.getRole().name());
		return new AuthResponse(token, null, token);
	}
	

	public AuthResponse login(LoginRequest request) {
		 
		 User user = userRepository.findByEmail(request.email).orElseThrow(() -> new RuntimeException("User not found"));
		 
		 
		 if(!passwordEncoder.matches(request.password, user.getPassword()))
			 throw new RuntimeException("Invalid credentials");
		 
		 String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
		 return new AuthResponse(token, null, token);
		 
	}
}
