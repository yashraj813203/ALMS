package com.alms.requestDto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LectureRequestDto {

    @NotBlank(message = "Lecture title is required")
    private String title;

    private String videoUrl;
    private String duration; // e.g. "15:45"

    private Long courseId;
}
