package com.fcl.pankhwebservice.Controller;

import com.fcl.pankhwebservice.DTO.ApiResponse;
import com.fcl.pankhwebservice.DTO.FeedbackOptionDTO;
import com.fcl.pankhwebservice.Service.FeedbackOptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/feedback-options")
public class FeedbackOptionController {

    private final FeedbackOptionService feedbackOptionService;

    public FeedbackOptionController(FeedbackOptionService feedbackOptionService) {
        this.feedbackOptionService = feedbackOptionService;
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<FeedbackOptionDTO>> createFeedbackOption(@RequestBody FeedbackOptionDTO feedbackOptionDTO , @RequestParam Long questionId) {
        FeedbackOptionDTO createdOption = feedbackOptionService.createFeedbackOption(feedbackOptionDTO,questionId);
        ApiResponse<FeedbackOptionDTO> response = new ApiResponse<>("200", "Feedback option created successfully", createdOption);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<FeedbackOptionDTO>> updateFeedbackOption(@PathVariable("id") Long feedbackOptionId,
                                                                               @RequestBody FeedbackOptionDTO feedbackOptionDTO) {
        FeedbackOptionDTO updatedOption = feedbackOptionService.updateFeedbackOption(feedbackOptionId, feedbackOptionDTO);
        ApiResponse<FeedbackOptionDTO> response = new ApiResponse<>("200", "Feedback option updated successfully", updatedOption);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/deactivate/{id}")
    public ResponseEntity<ApiResponse<Void>> deactivateFeedbackOption(@PathVariable("id") Long feedbackOptionId) {
        feedbackOptionService.deactivateFeedbackOptions(feedbackOptionId);
        ApiResponse<Void> response = new ApiResponse<>("200", "Feedback option deactivated successfully", null);
        return ResponseEntity.ok(response);
    }
}
