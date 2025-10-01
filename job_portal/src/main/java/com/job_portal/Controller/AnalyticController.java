
package com.job_portal.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.job_portal.DTO.ApplicationTrackDTO;
import com.job_portal.DTO.DashBoardDTO;
import com.job_portal.Service.AnalyticService;

@RestController
@RequestMapping("/api/dashBoard")
public class AnalyticController {

	@Autowired
	private AnalyticService analyticService;
	
	@GetMapping("/summery")
	public ResponseEntity <DashBoardDTO>getSummery()
	
	{
		return ResponseEntity.ok(analyticService.getSummery());
	}
	
	@GetMapping("/applications/weekly")
    public ResponseEntity<List<ApplicationTrackDTO>> getWeeklyTrackers()
	
	{
		return ResponseEntity.ok(analyticService.getWeeklyApplicationsTracker());
	}
	 
}