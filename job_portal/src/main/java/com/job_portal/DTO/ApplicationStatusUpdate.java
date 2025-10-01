package com.job_portal.DTO;

import com.job_portal.Enum.Status;

public class ApplicationStatusUpdate 
{
	public Long applicationId;
	public Status status;
	
	public ApplicationStatusUpdate()
	{
		
	}
	public ApplicationStatusUpdate(Long applicationId,Status status)
	{
		this.applicationId=applicationId;
		this.status=status;
	}
	public Long getApplicationId() {
		return applicationId;
	}
	public void setApplicationId(Long applicationId) {
		this.applicationId = applicationId;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}

}
