package com.alms.requestDto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseRequestDto {

    @NotBlank(message = "Title is required")
    private String title;

    private String description;
    private String thumbnailUrl;

    private Long teacherId;
    private Long categoryId;
}
