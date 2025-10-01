package com.job_portal.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.job_portal.DTO.JobPostDTO;
import com.job_portal.Entity.JobPost;
import com.job_portal.Enum.JobType;
import com.job_portal.Repository.JobPostRepository;

@Service
public class JobPostService 
{
@Autowired
private JobPostRepository jobPostRepository;
public JobPost createJob(JobPostDTO dto)
{
	JobPost job=new JobPost();
	
	job.setId(dto.id);
	job.setCompanyName(dto.companyName);
	job.setJobDescription(dto.jobDescription);
	job.setJobLocation(dto.jobLoction);
	job.setJobTitle(dto.jobTitle);
	job.setJobType(dto.jobType);
	job.setPostDate(dto.postDate);
	job.setDeadLineDate(dto.deadLineDate);
	job.setRecruiterEmail(dto.recruiterEmail);
	
	return jobPostRepository.save(job);
}
public List<JobPost>getAllJobs(){
	return  jobPostRepository.findAll();
}
public List<JobPost>getJobByRecruiter(String recruiterEmail)
{
	return jobPostRepository.findByRecruiterEmail(recruiterEmail);
}

public List<JobPost>searchJobByCompanyName(String companyNmae)
{
	return jobPostRepository.findByCompanyName(companyNmae);
}
public List<JobPost>searchJobByJobTitle(String jobTitle)
{
	return jobPostRepository.findByJobTitle(jobTitle);
}
public List<JobPost>searchJobByJobType(JobType jobType)
{
	return jobPostRepository.findByJobType(jobType);
}
public List<JobPost>searchJobByJobLocation(String jobLocation)
{
	return jobPostRepository.findByJobLocation(jobLocation);
}
}
