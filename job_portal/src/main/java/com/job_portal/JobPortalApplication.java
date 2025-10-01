package com.job_portal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages   = "com.job_portal.Entity")
@ComponentScan(basePackages = "com.job_portal")
@EnableJpaRepositories(basePackages = "com.job_portal.Repository")
@EnableEurekaServer
@EnableDiscoveryClient

public class JobPortalApplication {

	public static void main(String[] args) {
		SpringApplication.run(JobPortalApplication.class, args);
	}

}












//(scanBasePackages = {
//		"com.job_portal.recruiter",
//		"com.job_portal.config",
//		"com.job_portal.common"
//})