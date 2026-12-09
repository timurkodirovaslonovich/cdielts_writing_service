package com.cdielts.writing.Dto;


import com.cdielts.writing.entity.Answer;
import lombok.Data;

import java.util.List;

@Data
public class WritingRequestDto {

    private final String text1;
    private final String text2;

    public WritingRequestDto(String passage2, String passage1) {
        this.text1 = passage2;
        this.text2 = passage1;
    }
}
