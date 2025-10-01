package com.job_portal.Service;

import java.io.ByteArrayInputStream;
import java.util.List;

import java.util.stream.Collectors;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.job_portal.DTO.PaidSubscriptiontDTO;
import com.job_portal.Entity.PaidSubscription;
import com.job_portal.Repository.PaidSubscriptionRepository;
import com.job_portal.Security.InvoiceGenerator;

@Service
public class PaidSubscriptionService 
{
@Autowired
private PaidSubscriptionRepository paidSubscriptionRepository;

public PaidSubscriptiontDTO creartSubscription(PaidSubscriptiontDTO dto)
{
	PaidSubscription sub =new PaidSubscription();
	
	sub.setId(dto.id);
	sub.setEmployeeId(dto.employeeId);
	sub.setRecruiterId(dto.recruiterId);
	sub.setPlanId(dto.planId);
	sub.setUserEmail(dto.userEmail);
	sub.setPaymentStatus(dto.paymentStatus);
	sub.setStartDate(dto.startDate);
	sub.setEndDate(dto.endDate);
	
	PaidSubscription saved=paidSubscriptionRepository.save(sub);
	return mapToDTO(saved);
}
public List<PaidSubscriptiontDTO>getSubscriptionByuserEmail(String userEmail)
{
	return paidSubscriptionRepository.findByUserEmail(userEmail).stream().map(this::mapToDTO).collect(Collectors.toList());
	
}
public List<PaidSubscriptiontDTO>getSubscriptionByEmployeeId(Long employeeId)
{
	return paidSubscriptionRepository.findByEmployeeId(employeeId).stream().map(this::mapToDTO).collect(Collectors.toList());
}
public List<PaidSubscriptiontDTO>getSubscriptionByRecruiterId(Long recruiterId)
{
	return paidSubscriptionRepository.findByRecruiterId(recruiterId).stream().map(this::mapToDTO).collect(Collectors.toList());
	
}
public List<PaidSubscriptiontDTO>getAll()
{
	return paidSubscriptionRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
}
public ByteArrayInputStream generateInvoic(Long id)
{
	PaidSubscription subscription =paidSubscriptionRepository.findById(id).orElseThrow(()-> new RuntimeErrorException(null, "Subscription not found"));
			 return InvoiceGenerator.generateInvoice(subscription, null);
}
private PaidSubscriptiontDTO mapToDTO(PaidSubscription sub)
{
	PaidSubscriptiontDTO dto = new PaidSubscriptiontDTO();
	
	dto.setId(sub.getId());
	dto.setEmployeeId(sub.getEmployeeId());
	dto.setRecruiterId(sub.getRecruiterId());
	dto.setPlanId(sub.getPlanId());
	dto.setUserEmail(sub.getUserEmail());
	dto.setPaymentStatus(sub.getPaymentStatus());
	dto.setInvoiceUrl(sub.getInvoiceUrl());
	dto.setStartDate(sub.getStartDate());
	dto.setEndDate(sub.getEndDate());
	  
	return dto;
}
  
}
