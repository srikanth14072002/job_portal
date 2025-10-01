package com.job_portal.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.job_portal.DTO.AdminDTO;
import com.job_portal.DTO.SystemStatusDTO;
import com.job_portal.DTO.UserStatusUpdateDTO;
import com.job_portal.Entity.Admin;
import com.job_portal.Enum.Role;
import com.job_portal.Repository.AdminRepository;

@Service
public class AdminService
{ 

	@Autowired
	private AdminRepository adminRepository;
	
	
	public List<AdminDTO>getAllUsers()
	
	{
		return adminRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
	}
	public List<AdminDTO>getUserByRole(Role role)
	{
		return adminRepository.findByRole(role).stream().map(this::toDTO).collect(Collectors.toList());
	}
	public AdminDTO updateUserStatus(UserStatusUpdateDTO dto)
	{
		Optional< Admin>optional=adminRepository.findById(dto.getUserId());
	
		if(!optional.isPresent())
		{
			throw new RuntimeException("user not find");
		}
		Admin user=optional.get();
		user.setActive(dto.active);
		adminRepository.save(user);
		
		return toDTO(user);
	}

	public SystemStatusDTO  getSystemStatus()
	{
		int totalUsers=(int )adminRepository.count();
		int totalEmployees=(int)adminRepository.count();
		int totalRecruitres=(int)adminRepository.count();
		int totalJobPosts=(int)adminRepository.count();
		int totalApplications=(int)adminRepository.count();
		
		
		SystemStatusDTO status=new SystemStatusDTO();
		status.setTotalUsers(totalUsers);
		status.setTotalEmployee(totalEmployees);
		status.setTotalRecruiters(totalRecruitres);
		status.setTotalJobPosts(totalJobPosts);
		status.setTotalApplications(totalApplications);
		
		
		
		 return status;
		
	}
	private AdminDTO toDTO(Admin admin)
	{
		AdminDTO dto=new AdminDTO();
		
		dto.setId(admin.getId());
		dto.setEmail(admin.getEmail());
		dto.setRole(admin.getRole());
		dto.setActive(admin.isActive());
		
		return dto;
	}
	
}
