package com.fcl.pankhwebservice.ServiceImpl;

import com.fcl.pankhwebservice.DTO.FeedbackOptionDTO;
import com.fcl.pankhwebservice.Exception.ErrorException;
import com.fcl.pankhwebservice.Exception.ResourceNotFoundException;
import com.fcl.pankhwebservice.Model.FeedbackOption;
import com.fcl.pankhwebservice.Model.FeedbackQuestion;
import com.fcl.pankhwebservice.Respository.FeedbackOptionRepo;
import com.fcl.pankhwebservice.Respository.FeedbackQuestionRepo;
import com.fcl.pankhwebservice.Service.FeedbackOptionService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class FeedbackOptionServiceImpl implements FeedbackOptionService {

    private final FeedbackOptionRepo feedbackOptionRepo;
    private final ModelMapper modelMapper;
    private final FeedbackQuestionRepo feedbackQuestionRepo;

    public FeedbackOptionServiceImpl(FeedbackOptionRepo feedbackOptionRepo, ModelMapper modelMapper, FeedbackQuestionRepo feedbackQuestionRepo) {
        this.feedbackOptionRepo = feedbackOptionRepo;
        this.modelMapper = modelMapper;
        this.feedbackQuestionRepo = feedbackQuestionRepo;
    }


    @Override
    public FeedbackOptionDTO createFeedbackOption(FeedbackOptionDTO feedbackOptionDTO , Long questionId) {
        FeedbackQuestion question = feedbackQuestionRepo.findById(questionId)
                .orElseThrow(() -> new ResourceNotFoundException("Question", "ID", questionId));

        // 🔐 Only certain question types can have options
        if (question.getQuestionType() == FeedbackQuestion.QuestionType.TEXT) {
            throw new ErrorException("TEXT questions cannot have options");
        }

        FeedbackOption option = new FeedbackOption();
        option.setQuestion(question);
        option.setOptionText(feedbackOptionDTO.getOptionText());
        option.setOptionValue(feedbackOptionDTO.getOptionValue());
        option.setOrderNo(feedbackOptionDTO.getOrderNo());
        option.setActive(true);

        FeedbackOption saved = feedbackOptionRepo.save(option);
        return modelMapper.map(saved, FeedbackOptionDTO.class);
    }

    @Override
    public FeedbackOptionDTO updateFeedbackOption(Long feedbackOptionId, FeedbackOptionDTO feedbackOptionDTO) {
        FeedbackOption option = feedbackOptionRepo.findById(feedbackOptionId)
                .orElseThrow(() -> new ResourceNotFoundException("Feedback Option", "ID", feedbackOptionId));

        option.setOptionText(feedbackOptionDTO.getOptionText());
        option.setOptionValue(feedbackOptionDTO.getOptionValue());
        option.setOrderNo(feedbackOptionDTO.getOrderNo());

        FeedbackOption updated = feedbackOptionRepo.save(option);
        return modelMapper.map(updated, FeedbackOptionDTO.class);
    }

    @Override
    public void deactivateFeedbackOptions(Long feedbackOptionId) {
        FeedbackOption option = feedbackOptionRepo.findById(feedbackOptionId)
                .orElseThrow(() -> new ResourceNotFoundException("Feedback Option", "ID", feedbackOptionId));
        feedbackOptionRepo.deactivateByQuestionId(option.getQuestion().getId());
    }
}
