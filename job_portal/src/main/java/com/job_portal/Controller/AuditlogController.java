package com.job_portal.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.job_portal.DTO.AuditLogDTO;
import com.job_portal.Service.AuditLongService;

@RestController
@RequestMapping("/api/auditLogs")
public class AuditlogController {

	@Autowired
	
	private AuditLongService auditLongService;
	
	@PostMapping
	public ResponseEntity<String> getlogAction(@RequestBody AuditLogDTO dto)
	{
		dto.setTimeStamp(LocalDateTime.now());
		auditLongService.logAction(dto);
		return ResponseEntity.ok("Log is saved");
	}
	@GetMapping("/log/{module}")
	
	public ResponseEntity<List<AuditLogDTO>> getLogsByModule(@PathVariable String module)
	{
		return ResponseEntity.ok(auditLongService.getLogBymodule(module));
	}
	@GetMapping("/log/{actor}")
	public ResponseEntity<List<AuditLogDTO>>getLogsByActor(@PathVariable String actor)
	{
		return ResponseEntity.ok(auditLongService.getLogsByActor(actor)) ;
	}
}
