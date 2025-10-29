package com.app.skill_cloud.repository;

import com.app.skill_cloud.model.EmployeeCertificates;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CertificateRepository extends JpaRepository<EmployeeCertificates, Long> {
}
