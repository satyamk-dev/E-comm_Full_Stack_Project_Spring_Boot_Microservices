package com.example.user_service.dto;

/**
 * FIX #3: Renamed 'name' -> 'fullName' to match User entity field.
 * Removed orphan 'role' field (no matching field in User entity).
 * BeanUtils.copyProperties maps by property name, so field names must match.
 */
public class UserResponse {
    private Long id;
    private String mobile;
    private String fullName;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
}
