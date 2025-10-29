package com.app.skill_cloud.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name="skill_category")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SkillCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id", nullable = false, length = 20,unique = true)
    private Long categoryId;

    @Column(name = "category_name")
    private String categoryName;

    // Add one-to-many relationship
    @OneToMany(mappedBy = "skillCategory", cascade = CascadeType.ALL)
    private List<Tool> tools = new ArrayList<>();
}
