 package com.job_portal.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.job_portal.DTO.AuthResponse;
import com.job_portal.DTO.LoginRequest;
import com.job_portal.DTO.RegisterRequest;
import com.job_portal.Service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController 
{
    @Autowired
	private AuthService authService;
	
	@PostMapping("/register")
	public ResponseEntity<AuthResponse>register(@RequestBody RegisterRequest request){
		
		return ResponseEntity.ok(authService.register(request));
		
	}
	@PostMapping("/login")
	public ResponseEntity<AuthResponse>login(@RequestBody LoginRequest request)
	{
		return ResponseEntity.ok(authService.login(request));
	}
}
  