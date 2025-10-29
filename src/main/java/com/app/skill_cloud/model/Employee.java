package com.app.skill_cloud.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @Column(name = "employee_id", nullable = false, length = 20,unique = true)
    @NotBlank(message = "Employee ID is required")
    private String employeeId;

    @Column(nullable = false)
    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Email must be valid")
    @Column(nullable = false, unique = true, length = 255)
    @NotBlank(message = "Email is required")
    private String email;

    @Column(nullable = false)
    @NotBlank(message = "Password is required")
    private String password;

    @Column(name = "password_reset_required", nullable = false)
    private boolean passwordResetRequired = false;

    @Column(length = 500)
    private String summary;

    @Column(nullable = false)
    private String role;

    @Column(name = "date_of_joining", nullable = false)
    @NotNull(message = "Joining date is required")
    @PastOrPresent(message = "Joining date cannot be in future")
    private LocalDate dateOfJoining;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    List<EmployeeSkill> employeeSkill=new ArrayList<>();

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    List<EmployeeCertificates> certificate=new ArrayList<>();

}
