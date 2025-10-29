package com.app.skill_cloud.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.security.PrivateKey;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name ="tools")
@Getter
@Setter
@NoArgsConstructor
public class Tool {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="tool_id")
    private Long toolid;
    private String toolName;

    @ManyToOne
    @JoinColumn(name = "category_id", referencedColumnName = "category_id")
    private SkillCategory skillCategory;

    @OneToMany(mappedBy = "tool",cascade = CascadeType.ALL)
    List<EmployeeSkill> employeeSkillList=new ArrayList<>();

    public Tool(Long toolId) {
        this.toolid=toolId;
    }
}
