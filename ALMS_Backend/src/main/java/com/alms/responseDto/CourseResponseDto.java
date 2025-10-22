package com.alms.responseDto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseResponseDto {

    private Long id;
    private String title;
    private String description;
    private String thumbnailUrl;

    private String teacherName;
    private String categoryName;
}
