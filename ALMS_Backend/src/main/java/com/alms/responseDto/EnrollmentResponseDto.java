package com.alms.responseDto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EnrollmentResponseDto {

    private Long id;
    private String studentName;
    private String courseTitle;
    private LocalDate enrolledOn;
}
