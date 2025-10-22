package com.alms.responseDto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotesResponseDto {

    private Long id;
    private String title;
    private String content;
    private String fileUrl;
    private String courseTitle;
}
