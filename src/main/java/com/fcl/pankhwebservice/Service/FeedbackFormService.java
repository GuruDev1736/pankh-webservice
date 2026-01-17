package com.fcl.pankhwebservice.Service;

import com.fcl.pankhwebservice.DTO.FeedbackFormDTO;
import com.fcl.pankhwebservice.DTO.FeedbackQuestionDTO;

import java.util.List;

public interface FeedbackFormService {

    FeedbackFormDTO createFeedbackForm(FeedbackFormDTO feedbackFormDTO, Long programId);

    FeedbackFormDTO updateFeedbackForm(Long feedbackFormId, FeedbackFormDTO feedbackFormDTO);

    List<FeedbackFormDTO> getAllFeedbackFormsByProgramId(Long programId);

    void activateFeedbackForm(Long feedbackFormId);

    void deactivateFeedbackForm(Long feedbackFormId);

    void deleteFeedbackForm(Long feedbackFormId);
}
