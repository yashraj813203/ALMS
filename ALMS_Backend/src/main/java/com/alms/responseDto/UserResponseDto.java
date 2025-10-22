package com.alms.responseDto;

import lombok.*;

/**
 * DTO for sending user data as response.
 * Used for outbound responses (GET).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDto {

    private Long id;

    private String name;

    private String email;

    private String role;

    private boolean active;
}
