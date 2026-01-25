package com.fcl.pankhwebservice.ServiceImpl;

import com.fcl.pankhwebservice.DTO.FeedbackQuestionDTO;
import com.fcl.pankhwebservice.Exception.ErrorException;
import com.fcl.pankhwebservice.Exception.ResourceNotFoundException;
import com.fcl.pankhwebservice.Model.FeedbackForm;
import com.fcl.pankhwebservice.Model.FeedbackOption;
import com.fcl.pankhwebservice.Model.FeedbackQuestion;
import com.fcl.pankhwebservice.Respository.FeedbackFormRepo;
import com.fcl.pankhwebservice.Respository.FeedbackOptionRepo;
import com.fcl.pankhwebservice.Respository.FeedbackQuestionRepo;
import com.fcl.pankhwebservice.Service.FeedbackQuestionService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FeedbackQuestionServiceImpl implements FeedbackQuestionService {

    private final FeedbackQuestionRepo feedbackQuestionRepo;
    private final ModelMapper modelMapper;
    private final FeedbackFormRepo feedbackFormRepo;
    private final FeedbackOptionRepo optionRepo;

    public FeedbackQuestionServiceImpl(FeedbackQuestionRepo feedbackQuestionRepo, ModelMapper modelMapper, FeedbackFormRepo feedbackFormRepo, FeedbackOptionRepo optionRepo) {
        this.feedbackQuestionRepo = feedbackQuestionRepo;
        this.modelMapper = modelMapper;
        this.feedbackFormRepo = feedbackFormRepo;
        this.optionRepo = optionRepo;
    }

    @Override
    public FeedbackQuestionDTO createFeedbackQuestion(FeedbackQuestionDTO feedbackQuestionDTO, Long feedbackFormId , Long parentQuestionId , Long triggerOptionId) {
        FeedbackForm form = feedbackFormRepo.findById(feedbackFormId)
                .orElseThrow(() -> new ResourceNotFoundException("Feedback Form", "ID", feedbackFormId));

        FeedbackQuestion question = new FeedbackQuestion();
        question.setForm(form);
        question.setQuestionText(feedbackQuestionDTO.getQuestionText());
        question.setQuestionType(feedbackQuestionDTO.getQuestionType());
        question.setActive(true);
        question.setOrderNo(feedbackQuestionDTO.getOrderNo());

        // 🔹 Sub-question logic
        if (parentQuestionId != null) {

            FeedbackQuestion parent = feedbackQuestionRepo.findById(parentQuestionId)
                    .orElseThrow(() -> new ResourceNotFoundException("Parent Question", "ID", parentQuestionId));

            question.setParentQuestion(parent);

            if (triggerOptionId == null) {
                throw new ErrorException("Trigger option required for sub-question");
            }

            FeedbackOption triggerOption = optionRepo.findById(triggerOptionId)
                    .orElseThrow(() -> new ResourceNotFoundException("Trigger Option", "ID", triggerOptionId));

            question.setTriggerOption(triggerOption);
        }

        FeedbackQuestion saved = feedbackQuestionRepo.save(question);

        return modelMapper.map(saved, FeedbackQuestionDTO.class);

    }

    @Transactional
    @Override
    public FeedbackQuestionDTO updateFeedbackQuestion(Long feedbackQuestionId, FeedbackQuestionDTO feedbackQuestionDTO , Long parentQuestionId , Long triggerOptionId) {
        FeedbackQuestion question = feedbackQuestionRepo.findById(feedbackQuestionId)
                .orElseThrow(() -> new ResourceNotFoundException("Feedback Question", "ID", feedbackQuestionId));
        question.setQuestionText(feedbackQuestionDTO.getQuestionText());
        question.setQuestionType(feedbackQuestionDTO.getQuestionType());
        question.setOrderNo(feedbackQuestionDTO.getOrderNo());

        if (parentQuestionId != null) {

            FeedbackQuestion parent = feedbackQuestionRepo.findById(parentQuestionId)
                    .orElseThrow(() -> new ResourceNotFoundException("Parent Question", "ID", parentQuestionId));

            question.setParentQuestion(parent);

            if (triggerOptionId == null) {
                throw new ErrorException("Trigger option required for sub-question");
            }

            FeedbackOption triggerOption = optionRepo.findById(triggerOptionId)
                    .orElseThrow(() -> new ResourceNotFoundException("Trigger Option", "ID", triggerOptionId));

            question.setTriggerOption(triggerOption);
        }

        FeedbackQuestion updated = feedbackQuestionRepo.save(question);

        return modelMapper.map(updated, FeedbackQuestionDTO.class);
    }

    @Transactional(readOnly = true)
    @Override
    public List<FeedbackQuestionDTO> getFeedbackQuestions(Long feedbackFormId) {
        FeedbackForm form = feedbackFormRepo.findById(feedbackFormId)
                .orElseThrow(() -> new ResourceNotFoundException("Feedback Form", "ID", feedbackFormId));

        List<FeedbackQuestion> questions = feedbackQuestionRepo.findMainQuestions(feedbackFormId);

        return questions.stream()
                .map(question -> modelMapper.map(question, FeedbackQuestionDTO.class))
                .toList();
    }

    @Transactional
    @Override
    public void deleteFeedbackQuestion(Long feedbackQuestionId) {
        FeedbackQuestion question = feedbackQuestionRepo.findById(feedbackQuestionId)
                .orElseThrow(() -> new ResourceNotFoundException("Question", "ID", feedbackQuestionId));

        // 🔹 If main question → delete children first
        if (question.getParentQuestion() == null) {
            deactivateSubQuestions(question);
        }

        // 🔹 Deactivate options
        optionRepo.deactivateByQuestionId(question.getId());

        // 🔹 Deactivate question itself
        question.setActive(false);
        feedbackQuestionRepo.save(question);
    }

    private void deactivateSubQuestions(FeedbackQuestion parent) {

        for (FeedbackQuestion sub : parent.getSubQuestions()) {
            optionRepo.deactivateByQuestionId(sub.getId());
            sub.setActive(false);
            feedbackQuestionRepo.save(sub);
        }
    }
}
