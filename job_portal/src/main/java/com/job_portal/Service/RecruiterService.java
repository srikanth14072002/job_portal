package com.job_portal.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.job_portal.DTO.RecruiterDTO;
import com.job_portal.Entity.Recruiter;
import com.job_portal.Repository.RecruiterRepository;


@Service
public class RecruiterService 
{
@Autowired
private  RecruiterRepository recruiterRepository;

public Recruiter createOrUpdateRecruiter(RecruiterDTO dto)
{
	Optional<Recruiter>existing=recruiterRepository.findByRecruiterEmail(dto.recruiterEmail);
	
	Recruiter recruiter=existing.orElse(new Recruiter());
	
	recruiter.setId(dto.id);
	recruiter.setRecruitersName(dto.recruiterName);
	recruiter.setCompanyName(dto.companyName);
	recruiter.setRecruiterEmail(dto.recruiterEmail); 
	recruiter.setRecruiterPhone(dto.recruiterPhone);
	recruiter.setDesignation(dto.designation);
	return recruiterRepository.save(recruiter);
}

public Recruiter getRecruiterByEmail(String recruiteremail)

{
	return recruiterRepository.findByRecruiterEmail(recruiteremail).orElseThrow(()-> new RuntimeException("Recruiter not found"));
}
}
