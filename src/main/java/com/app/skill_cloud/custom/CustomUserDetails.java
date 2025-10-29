package com.app.skill_cloud.custom;
import com.app.skill_cloud.model.Employee;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Getter
@Setter
public class CustomUserDetails implements UserDetails {

    private final Employee employee;

    public CustomUserDetails(Employee employee) {
        this.employee = employee;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + employee.getRole().toUpperCase()));  // Customize as needed
    }

    @Override
    public String getPassword() {
        return employee.getPassword();  // Must match your DB
    }

    @Override
    public String getUsername() {
        return employee.getEmployeeId();  // Or whatever field is used for login
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;  // Customize if needed
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;  // Customize based on your DB
    }
}
