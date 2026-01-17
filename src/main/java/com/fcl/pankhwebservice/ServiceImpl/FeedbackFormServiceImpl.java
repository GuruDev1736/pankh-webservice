package com.fcl.pankhwebservice.ServiceImpl;

import com.fcl.pankhwebservice.DTO.FeedbackFormDTO;
import com.fcl.pankhwebservice.Exception.ResourceNotFoundException;
import com.fcl.pankhwebservice.Model.FeedbackForm;
import com.fcl.pankhwebservice.Model.Program;
import com.fcl.pankhwebservice.Respository.FeedbackFormRepo;
import com.fcl.pankhwebservice.Respository.ProgramRepo;
import com.fcl.pankhwebservice.Service.FeedbackFormService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;

import java.util.List;

@Service
public class FeedbackFormServiceImpl implements FeedbackFormService {

    private final ModelMapper modelMapper;
    private final FeedbackFormRepo feedbackFormRepo;
    private final ProgramRepo programRepo;

    public FeedbackFormServiceImpl(ModelMapper modelMapper, FeedbackFormRepo feedbackFormRepo, ProgramRepo programRepo) {
        this.modelMapper = modelMapper;
        this.feedbackFormRepo = feedbackFormRepo;
        this.programRepo = programRepo;
    }

    @Override
    public FeedbackFormDTO createFeedbackForm(FeedbackFormDTO feedbackFormDTO, Long programId) {
        Program program = programRepo.findById(programId).orElseThrow(() -> new ResourceNotFoundException("Program", "ID", programId));
        FeedbackForm form = modelMapper.map(feedbackFormDTO, FeedbackForm.class);
        form.setProgram(program);
        FeedbackForm savedForm = feedbackFormRepo.save(form);
        return modelMapper.map(savedForm, FeedbackFormDTO.class);
    }

    @Override
    public FeedbackFormDTO updateFeedbackForm(Long feedbackFormId, FeedbackFormDTO feedbackFormDTO) {
        FeedbackForm feedbackForm = feedbackFormRepo.findById(feedbackFormId).orElseThrow(() -> new ResourceNotFoundException("Feedback Form", "ID", feedbackFormId));
        feedbackForm.setTitle(feedbackFormDTO.getTitle());
        FeedbackForm updatedForm = feedbackFormRepo.save(feedbackForm);
        return modelMapper.map(updatedForm, FeedbackFormDTO.class);
    }

    @Override
    public List<FeedbackFormDTO> getAllFeedbackFormsByProgramId(Long programId) {
        Program program = programRepo.findById(programId).orElseThrow(() -> new ResourceNotFoundException("Program", "ID", programId));
        return feedbackFormRepo.findAllByProgramId(programId).stream().map(feedbackForm -> modelMapper.map(feedbackForm, FeedbackFormDTO.class)).toList();
    }

    @Override
    public void activateFeedbackForm(Long feedbackFormId) {
        FeedbackForm feedbackForm = feedbackFormRepo.findById(feedbackFormId).orElseThrow(() -> new ResourceNotFoundException("Feedback Form", "ID", feedbackFormId));
        feedbackForm.setActive(true);
        feedbackFormRepo.save(feedbackForm);
    }

    @Override
    public void deactivateFeedbackForm(Long feedbackFormId) {
        FeedbackForm feedbackForm = feedbackFormRepo.findById(feedbackFormId).orElseThrow(() -> new ResourceNotFoundException("Feedback Form", "ID", feedbackFormId));
        feedbackForm.setActive(false);
        feedbackFormRepo.save(feedbackForm);
    }

    @Override
    public void deleteFeedbackForm(Long feedbackFormId) {
        FeedbackForm feedbackForm = feedbackFormRepo.findById(feedbackFormId).orElseThrow(() -> new ResourceNotFoundException("Feedback Form", "ID", feedbackFormId));
        feedbackFormRepo.delete(feedbackForm);
    }
}
