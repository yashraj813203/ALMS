package com.alms.responseDto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LectureResponseDto {

    private Long id;
    private String title;
    private String videoUrl;
    private String duration;
    private String courseTitle;
}
