package com.job_portal.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.job_portal.DTO.EmployeeDTO;
import com.job_portal.Entity.Employee;
import com.job_portal.Repository.EmployeeRepository;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepository employeeRepository;
	
	public EmployeeDTO getEmployeeDTOByEmail(String email)
	{
		Employee emp= employeeRepository.findByEmail(email);
		if(emp==null)return null;
		{
			return new EmployeeDTO(
					emp.getId(),
					emp.getName(),
					emp.getEmail(),
					emp.getPhoneno(),
					emp.getQulification(),
					emp.getResumeURL());
		}
	}
		public EmployeeDTO updateProfile(EmployeeDTO dto){
			Employee employee=employeeRepository.findByEmail(dto.email);
			if(employee==null)
			{
				employee=new Employee();
				employee.setEmail(dto.email);
			}
			employee.setId(dto.id);
			employee.setName(dto.name);
			employee.setEmail(dto.email);
			employee.setPhoneno(dto.phoneno);
			employee.setQulification(dto.qulification);
			employee.setResumeURL(dto.resumeURL);
			
			
			
			Employee saved=employeeRepository.save(employee);
			return new EmployeeDTO(saved.getId(),
					saved.getName(),
					saved.getEmail(),
					saved.getPhoneno(),
					saved.getQulification(),
					saved.getResumeURL()
					);
		}
	}
	
		


