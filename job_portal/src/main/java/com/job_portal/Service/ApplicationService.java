package com.job_portal.Service;


import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.job_portal.DTO.ApplicationResponseDTO;
import com.job_portal.DTO.ApplicationStatusUpdate;
import com.job_portal.Entity.Application;
import com.job_portal.Enum.Status;
import com.job_portal.Repository.ApplicationRepository;

@Service
public class ApplicationService {
	@Autowired
	private ApplicationRepository  applicationRepository;
	
	public ApplicationResponseDTO applyJob (ApplicationResponseDTO dto)
	{
		Application app=new Application();
		
		app.setId(dto.id);
		app.setJobId(dto.jobId);
		app.setEmployeeEmail(dto.employeeEmail);
		app.setRecruiterEmail(dto.recruiterEmail);
		app.setStatus(dto.status);
		app.setResumeURL(dto.resumeURL);
		
		applicationRepository.save(app);
		
		return mapToDTO(app);
	}
	public List<ApplicationResponseDTO>getByEmployeeEmail(String employeeEmail)
	{
		return applicationRepository.findByEmployeeEmail(employeeEmail).stream().map(this::mapToDTO).collect(Collectors.toList());
	}
	public List<ApplicationResponseDTO>getByJobId(Long jobId)
	{
		return applicationRepository.findByJobId(jobId).stream().map(this::mapToDTO).collect(Collectors.toList());
	}
	public List<ApplicationResponseDTO>findByRecruiterEmail(String recruiterEmail)
	{
		return applicationRepository.findByRecruiterEmail(recruiterEmail).stream().map(this::mapToDTO).collect(Collectors.toList());
	}
	public ApplicationResponseDTO updateApplicationStatus(ApplicationStatusUpdate dto) {
		Optional<Application>optional=applicationRepository.findById(dto.getApplicationId());
		if(!optional.isPresent())
		{
			throw new RuntimeException("Application not found");
			
		} 
		Application app=optional.get();
		try {
			
			Status newStatus =Status.valueOf(dto.getStatus().toString()) ;
			app.setStatus(Status.valueOf(dto.status.toString()));
		}
		catch(IllegalArgumentException e){
			throw new RuntimeException("Invoild status"+dto.status);
			
		}
		applicationRepository.save(app);
		return mapToDTO(app);
	}
//		Application app=applicationRepository.findByApplicationId(update.applicationId);
//		app.setStatus(update.status);
	private ApplicationResponseDTO mapToDTO(Application app)
	{
		ApplicationResponseDTO dto=new ApplicationResponseDTO();
		dto.setId(app.getId());
		dto.setJobId(app.getJobId());
		dto.setEmployeeEmail(app.getEmployeeEmail());
		dto.setStatus(app.getStatus());
		return dto;
	}
 
}
