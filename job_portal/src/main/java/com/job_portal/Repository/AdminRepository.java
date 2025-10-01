package com.job_portal.Repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.job_portal.Entity.Admin;
import com.job_portal.Enum.Role;

//import java.util.List;
//import java.util.Optional;
//
//import javax.management.relation.Role;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import com.job_portal.Entity.Admin;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long>
{
List<Admin>findByRole(Role role);
Optional<Admin>findById(Long id);
}
