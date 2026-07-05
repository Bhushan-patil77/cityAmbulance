package com.cityambulance.cityambulance.user.dto;

import com.cityambulance.cityambulance.common.enums.Role;
import com.cityambulance.cityambulance.common.enums.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String mobileNumber;
    private String email;
    private Role role;
    private UserStatus userStatus;
    private Boolean online;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
