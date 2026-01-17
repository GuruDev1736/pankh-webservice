package com.fcl.pankhwebservice.Controller;

import com.fcl.pankhwebservice.DTO.ApiResponse;
import com.fcl.pankhwebservice.DTO.FeedbackFormDTO;
import com.fcl.pankhwebservice.Service.FeedbackFormService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/form")
public class FeedbackFormController {

    private final FeedbackFormService feedbackFormService;

    public FeedbackFormController(FeedbackFormService feedbackFormService) {
        this.feedbackFormService = feedbackFormService;
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<FeedbackFormDTO>> createFeedbackForm(@RequestBody FeedbackFormDTO feedbackFormDTO, @RequestParam Long programId) {
        return ResponseEntity.ok(new ApiResponse<>("200", "Feedback Form Created Successfully", feedbackFormService.createFeedbackForm(feedbackFormDTO, programId)));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<FeedbackFormDTO>> updateFeedbackForm(@PathVariable("id") Long feedbackFormId, @RequestBody FeedbackFormDTO feedbackFormDTO) {
        return ResponseEntity.ok(new ApiResponse<>("200", "Feedback Form Updated Successfully", feedbackFormService.updateFeedbackForm(feedbackFormId, feedbackFormDTO)));
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<FeedbackFormDTO>>> getAllFeedbackForms(@RequestParam Long programId) {
        return ResponseEntity.ok(new ApiResponse<>("200", "Feedback Forms Fetched Successfully", feedbackFormService.getAllFeedbackFormsByProgramId(programId)));
    }

    @PutMapping("/activate/{id}")
    public ResponseEntity<ApiResponse<String>> activateFeedbackForm(@PathVariable("id") Long feedbackFormId) {
        feedbackFormService.activateFeedbackForm(feedbackFormId);
        return ResponseEntity.ok(new ApiResponse<>("200", "Feedback Form Activated Successfully", ""));
    }

    @PutMapping("/deactivate/{id}")
    public ResponseEntity<ApiResponse<String>> deactivateFeedbackForm(@PathVariable("id") Long feedbackFormId) {
        feedbackFormService.deactivateFeedbackForm(feedbackFormId);
        return ResponseEntity.ok(new ApiResponse<>("200", "Feedback Form Deactivated Successfully", ""));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<String>> deleteFeedbackForm(@PathVariable("id") Long feedbackFormId) {
        feedbackFormService.deleteFeedbackForm(feedbackFormId);
        return ResponseEntity.ok(new ApiResponse<>("200", "Feedback Form Deleted Successfully", ""));
    }
}
