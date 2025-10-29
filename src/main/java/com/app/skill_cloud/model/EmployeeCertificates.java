package com.app.skill_cloud.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.function.LongFunction;

@Entity
@Table(name="certificates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeCertificates {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "certification_id")
    private Long certificateId;

    @ManyToOne
    @JoinColumn(name = "employee_id", referencedColumnName = "employee_id")
    private Employee employee;

    @Column(name = "certification_name")
    private String certificationName;

    @Column(name = "issued_by")
    private String issuedBy;


    private LocalDate issuedDate;

    private LocalDate expiredDate;

}
