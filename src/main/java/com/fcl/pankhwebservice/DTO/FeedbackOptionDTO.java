package com.fcl.pankhwebservice.DTO;

import com.fcl.pankhwebservice.Model.FeedbackQuestion;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FeedbackOptionDTO {
    private Long id;
//    private FeedbackQuestion question;
    private String optionText;
    private String optionValue;
    private Integer orderNo;
}
