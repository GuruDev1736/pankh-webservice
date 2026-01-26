package com.fcl.pankhwebservice.Service;

import com.fcl.pankhwebservice.DTO.FeedbackQuestionDTO;

import java.util.List;

public interface FeedbackQuestionService {

    FeedbackQuestionDTO createFeedbackQuestion(FeedbackQuestionDTO feedbackQuestionDTO, Long feedbackFormId , Long parentQuestionId , Long triggerOptionId);
    FeedbackQuestionDTO updateFeedbackQuestion(Long feedbackQuestionId, FeedbackQuestionDTO feedbackQuestionDTO , Long parentQuestionId , Long triggerOptionId);
    List<FeedbackQuestionDTO> getFeedbackQuestions(Long feedbackFormId);
    void deleteFeedbackQuestion(Long feedbackQuestionId);

}
