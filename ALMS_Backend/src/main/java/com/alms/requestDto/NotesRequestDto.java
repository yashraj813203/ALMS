package com.alms.requestDto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotesRequestDto {

    @NotBlank(message = "Title is required")
    private String title;

    private String content;
    private String fileUrl;
    private Long courseId;
}
