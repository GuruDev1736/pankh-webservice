package com.fcl.pankhwebservice.Service;

import com.fcl.pankhwebservice.DTO.FeedbackOptionDTO;

public interface FeedbackOptionService {

    FeedbackOptionDTO createFeedbackOption(FeedbackOptionDTO feedbackOptionDTO , Long questionId);
    FeedbackOptionDTO updateFeedbackOption(Long feedbackOptionId ,   FeedbackOptionDTO feedbackOptionDTO);
    void deactivateFeedbackOptions(Long feedbackOptionId);

}
