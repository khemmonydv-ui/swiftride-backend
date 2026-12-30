package com.swiftride.dto;

import com.swiftride.enums.UserRole;
import com.swiftride.enums.UserStatus;
import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String fullName,
        String email,
        String phone,
        UserRole role,
        UserStatus status,
        LocalDateTime createdAt
) {}