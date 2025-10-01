package com.job_portal.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//import com.job_portal.DTO.ApplicationRequestDTO;
import com.job_portal.DTO.ApplicationResponseDTO;
import com.job_portal.DTO.ApplicationStatusUpdate;
import com.job_portal.Service.ApplicationService;

@RestController
@RequestMapping("/api/application")
public class ApplicationController 
{
@Autowired
private ApplicationService applicationService;


@PostMapping("/apply")
public ResponseEntity<String>apply(@RequestBody ApplicationResponseDTO dto)
{
	applicationService.applyJob(dto);
	return ResponseEntity.ok("Application Submmited");
}
@GetMapping("/job/{employeeEmail}")
public ResponseEntity<List<ApplicationResponseDTO>> getByEmployeeEmail(@PathVariable String employeeEmail)
{
	return ResponseEntity.ok(applicationService.getByEmployeeEmail(employeeEmail));
}

@GetMapping("/job{jobId}")
public ResponseEntity<List<ApplicationResponseDTO>> getByJobId(@PathVariable Long jobId)
{
	return ResponseEntity.ok(applicationService.getByJobId(jobId));
}
@GetMapping("/status")
public ResponseEntity<String>updateApplicationStatus(@RequestBody ApplicationStatusUpdate update)
{
	applicationService.updateApplicationStatus(update);
	return ResponseEntity.ok("Status Update");
}

}

