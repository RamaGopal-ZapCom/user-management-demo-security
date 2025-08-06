package com.example.usermanagement.dto;

import com.example.usermanagement.model.Role;
import com.example.usermanagement.model.Status;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Set;

public class UserDto {
    private Long userId;
    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String fullName;

    @NotNull
    private Role role;

    private String propertyId;

    private Set<String> departmentIds;

    private Status status;

    private String password;
    // getters and setters
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public String getPropertyId() { return propertyId; }
    public void setPropertyId(String propertyId) { this.propertyId = propertyId; }

    public Set<String> getDepartmentIds() { return departmentIds; }
    public void setDepartmentIds(Set<String> departmentIds) { this.departmentIds = departmentIds; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
