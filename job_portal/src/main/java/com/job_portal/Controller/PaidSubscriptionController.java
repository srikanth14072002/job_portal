package com.job_portal.Controller;

import java.io.ByteArrayInputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.job_portal.DTO.PaidSubscriptiontDTO;
import com.job_portal.Service.PaidSubscriptionService;

@RestController
@RequestMapping("/api/subscriptions")
public class PaidSubscriptionController 
{
@Autowired
private PaidSubscriptionService paidSubscriptionService;

@PostMapping("search")
public ResponseEntity<PaidSubscriptiontDTO>subscription(@RequestBody PaidSubscriptiontDTO dto)
{
	return ResponseEntity.ok(paidSubscriptionService.creartSubscription(dto));
}
@GetMapping("/user/{userEmail}")
public ResponseEntity<List<PaidSubscriptiontDTO>>getSubscriptionByUserEmail(@PathVariable String userEmail)
{
	return ResponseEntity.ok(paidSubscriptionService.getSubscriptionByuserEmail(userEmail));
}
@GetMapping("/user/{employeeId}")
public ResponseEntity<List<PaidSubscriptiontDTO>>getSubscriptionByEmployeeId(@PathVariable Long employeeId)
{
	return ResponseEntity.ok(paidSubscriptionService.getSubscriptionByEmployeeId(employeeId));
}
@GetMapping("/user/{recruiterId}")
public ResponseEntity<List<PaidSubscriptiontDTO>>getSubscriptionByRecruiterId(@PathVariable Long recruiterId)
{
	return ResponseEntity.ok(paidSubscriptionService.getSubscriptionByRecruiterId(recruiterId));
}

@PostMapping("create")
public ResponseEntity<List<PaidSubscriptiontDTO>> getAll(@RequestBody PaidSubscriptiontDTO dto)
{
	return ResponseEntity.ok(paidSubscriptionService.getAll());
}
@GetMapping("/invoice/{id}")
public ResponseEntity<InputStreamResource>downLoadInvoice(@PathVariable Long id){
	
	ByteArrayInputStream invoice = paidSubscriptionService.generateInvoic(id);
	HttpHeaders headers = new HttpHeaders();
	headers.add("Content-Disposition", "Inline; fileName=invoice.pdf");
	return ResponseEntity.ok().headers(headers).contentType(MediaType.APPLICATION_PDF).body(new InputStreamResource(invoice) );
}
}
