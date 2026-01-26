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
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FeedbackQuestionDTO {

    private Long id;
    private String questionText;
    private FeedbackQuestion.QuestionType questionType;
    private Long triggerOptionId;
    private Integer orderNo;
    private Boolean active;
    private Set<FeedbackOptionDTO> options;
    private Set<FeedbackQuestionDTO> subQuestions;
}
