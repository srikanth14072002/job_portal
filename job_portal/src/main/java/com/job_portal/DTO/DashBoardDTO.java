package com.job_portal.DTO;

public class DashBoardDTO 
{
	public long totalEmployee;
	public long totalRecruiter;
	public long totalJobs;
	public long totalApplications;

	
//	public DashBoarDTO() {
//		
//	}
//	public DashBoarDTO(long totalEmployee,long totalRecuruiter,long tatalJobs,long totalApplications)
//	{
//		this.totalEmployee=totalEmployee;
//		this.totalRecruiter=totalRecuruiter;
//		this.totalJobs=tatalJobs;
//		this.totalApplications=totalApplications;
//	}
	public long getTotalEmployee() {
		return totalEmployee;
	}
	public void setTotalEmployee(long totalEmployee) {
		this.totalEmployee = totalEmployee;
	}
	public long getTotalRecruiter() {
		return totalRecruiter;
	}
	public void setTotalRecruiter(long totalRecruiter) {
		this.totalRecruiter = totalRecruiter;
	}
	public long getTotalJobs() {
		return totalJobs;
	}
	public void setTotalJobs(long totalJobs) {
		this.totalJobs = totalJobs;
	}
	public long getTotalApplications() {
		return totalApplications;
	}
	public void setTotalApplications(long totalApplications) {
		this.totalApplications = totalApplications;
	}
	
}
