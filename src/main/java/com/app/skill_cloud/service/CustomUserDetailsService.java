package com.app.skill_cloud.service;

import com.app.skill_cloud.custom.CustomUserDetails;
import com.app.skill_cloud.exception.EmployeeNotFoundException;
import com.app.skill_cloud.model.Employee;
import com.app.skill_cloud.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    EmployeeRepository employeeRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {


      Employee employeeDetails=employeeRepository.findById(username).get();

        return new CustomUserDetails(employeeDetails);
    }
}
