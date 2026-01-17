package com.fcl.pankhwebservice.DTO;

import com.fcl.pankhwebservice.Model.FeedbackForm;
import com.fcl.pankhwebservice.Model.FeedbackOption;
import com.fcl.pankhwebservice.Model.FeedbackQuestion;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FeedbackQuestionDTO {

    private Long id;
    private String questionText;
    private FeedbackQuestion.QuestionType questionType;
//    private FeedbackQuestion parentQuestion;
//    private FeedbackOption triggerOption;
    private Integer orderNo;
    private boolean active;
    private List<FeedbackOptionDTO> options;
    private List<FeedbackQuestionDTO> subQuestions;
}
