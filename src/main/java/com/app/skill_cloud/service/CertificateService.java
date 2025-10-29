package com.app.skill_cloud.service;

import com.app.skill_cloud.exception.EmployeeNotFoundException;
import com.app.skill_cloud.model.Employee;
import com.app.skill_cloud.model.EmployeeCertificates;
import com.app.skill_cloud.repository.CertificateRepository;
import com.app.skill_cloud.repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class CertificateService {

    @Autowired
    CertificateRepository certificateRepository;

    @Autowired
    EmployeeRepository employeeRepository;

    //This method contains the implementation to add the certificate
    public String addCertifications(String employeeId,EmployeeCertificates employeeCertificates) throws EmployeeNotFoundException {

        Employee employeeDetails=employeeRepository.findById(employeeId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee doest not exist"));
        log.info("");
        employeeCertificates.setEmployee(employeeDetails); //to set the employee id
        certificateRepository.save(employeeCertificates); //To save the employee
        return "certificate added";
    }
}
