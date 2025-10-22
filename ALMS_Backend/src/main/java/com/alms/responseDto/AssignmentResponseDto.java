package com.alms.responseDto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssignmentResponseDto {

    private Long id;
    private String title;
    private String description;
    private String fileUrl;
    private String courseTitle;
}
