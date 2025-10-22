package com.alms.requestDto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssignmentRequestDto {

    @NotBlank(message = "Assignment title is required")
    private String title;

    private String description;
    private String fileUrl;
    private Long courseId;
}
