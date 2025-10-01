package com.job_portal.Security;

import java.util.Properties;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

@Configuration
public class MailConfig {

	@Bean
	public JavaMailSender getJavaMailSender() {
		
	
	JavaMailSenderImpl sender= new JavaMailSenderImpl();
	sender.setHost("smtp.gmail.com");
	sender.setPort(587);
	sender.setUsername("your-email@gmail.com");
	sender.setPassword("Your-app-password");
	
	Properties props= sender.getJavaMailProperties();
	
	props.put("mail.transport.protocal", "smtp");
	props.put("mail.smtp.auth", "true");
	props.put("mail.smtp.starttls.enable", "true");
	props.put("mail.debug", "true");
	
	return sender;
	
	}
	
}
//spring.application.name=job_portal
//
//spring.datasource.url=jdbc:mysql://localhost:3306/job_potal
//spring.datasource.username=root
//spring.datasource.password=raj@123456789
//
//
//#<======================= JPA========================>
//spring.jpa.hibernate.ddl-auto=create
//spring.jpa.show-sql=true
//spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL5Dialect
//spring.jpa.open-in-view:true
//
//#<========================DEBUG ===================>
//
//logging.level.org.hibernate.SQL=DEBUG
//logging.level.org.hibernate.type.descriptor.sql.BasicBinder=TRACE
//
//#<================ ServerConfig ======================>
//server-port:8081
//server.servlet.context-path:/api
//
//#<====================== JWT ========================>
//
//jwt.secret=zidioSecretKey
//jwt.expiration=86400000
//
//#<====================== Email============================>
//spring.mail.host=smtp.gmail.com
//spring.mail.port=587
//spring.mail.username=your-email@gmail.com
//spring.mail.password=your-app-password
//spring.mail.properties.mail.smtp.auth=true
//spring.mail.properties.mail.smtp.starttls.enable=true
//
//#<=================Cloudinary========================>
//cloudinary.cloud_name=YOUR_CLOUD_NAME
//cloudinary.api_key=YOUR_API_KEY
//cloudinary.api_secret=YOUR_API_SECRET
//
//#<====================== FileUpload ===================>
//spring.servlet.multipart.max-file-size=5MB
//spring.servlet.multipart.max-request-size=5MB
//
//#<====================== Eureka =======================>
//eureka.client.register-with-eureka:false
//eureka.clilent.fetch-registry:false
//eureka.client.service-url.defaultZone:http://localhost:8762:eureka
//eureka.instance.prefer-ip-address:true
// 
// 
//
//#<================= API GATEWAY ROUTES  ================>
//
//spring.cloud.gateway.routes[0].id:auth-service
//spring.cloud.gateway.routes[0].uri:lb://auth-service
//spring.cloud.gateway.routes[0].predicates[0]=path=/api/auth/**
//                             
//                             
//spring.cloud.gateway.routes[1].id:employee-service
//spring.cloud.gateway.routes[1].uri:lb://employee-service
//spring.cloud.gateway.routes[1].predicates[0]=path=/api/employee/**
//                             
//                             
//spring.cloud.gateway.routes[2].id:recruiter-service
//spring.cloud.gateway.routes[2].uri:lb://recruiter-service
//spring.cloud.gateway.routes[2].predicates[0]=path=recruiter/**
//                             
//                             
//spring.cloud.gateway.routes[3].id:jobPost-service
//spring.cloud.gateway.routes[3].uri:lb://jobPost-service
//spring.cloud.gateway.routes[3].predicates[0]=path=jobPost/**
//                             
//spring.cloud.gateway.routes[4].id:application-service
//spring.cloud.gateway.routes[4].uri:lb://application-service
//spring.cloud.gateway.routes[4].predicates[0]=path=application/**
//                             
//                             
// spring.cloud.gateway.routes[5].id:admin-service
//spring.cloud.gateway.routes[5].uri:http://localhost:7076
//spring.cloud.gateway.routes[5].predicates[0]=path=admin/** 
//
//#  <===================== CONFIG SERVER =========================>
//
//spring.cloud.config.url :http://localhost/8888
//spring.cloud.config.enableb:              
