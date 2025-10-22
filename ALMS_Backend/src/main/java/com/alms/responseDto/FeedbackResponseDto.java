package com.alms.responseDto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeedbackResponseDto {

    private Long id;
    private int rating;
    private String comment;
    private String studentName;
    private String courseTitle;
}
