package com.fcl.pankhwebservice.Controller;

import com.fcl.pankhwebservice.DTO.ApiResponse;
import com.fcl.pankhwebservice.DTO.FeedbackQuestionDTO;
import com.fcl.pankhwebservice.Service.FeedbackQuestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feedback-questions")
public class FeedbackQuestionController {

    private final FeedbackQuestionService feedbackQuestionService;

    public FeedbackQuestionController(FeedbackQuestionService feedbackQuestionService) {
        this.feedbackQuestionService = feedbackQuestionService;
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<FeedbackQuestionDTO>> createFeedbackQuestion(@RequestBody FeedbackQuestionDTO feedbackQuestionDTO , @RequestParam Long feedbackFormId , @RequestParam(required = false) Long parentQuestionId , @RequestParam(required = false) Long triggerOptionId) {
        FeedbackQuestionDTO createdQuestion = feedbackQuestionService.createFeedbackQuestion(feedbackQuestionDTO, feedbackFormId, parentQuestionId , triggerOptionId);
        ApiResponse<FeedbackQuestionDTO> response = new ApiResponse<>("200", "Feedback question created successfully", createdQuestion);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<FeedbackQuestionDTO>> updateFeedbackQuestion(@PathVariable("id") Long feedbackQuestionId, @RequestBody FeedbackQuestionDTO feedbackQuestionDTO , @RequestParam(required = false) Long parentQuestionId , @RequestParam(required = false) Long triggerOptionId) {
        FeedbackQuestionDTO updatedQuestion = feedbackQuestionService.updateFeedbackQuestion(feedbackQuestionId, feedbackQuestionDTO, parentQuestionId , triggerOptionId);
        ApiResponse<FeedbackQuestionDTO> response = new ApiResponse<>("200", "Feedback question updated successfully", updatedQuestion);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/form/{feedbackFormId}")
    public ResponseEntity<ApiResponse<java.util.List<FeedbackQuestionDTO>>> getFeedbackQuestions(@PathVariable Long feedbackFormId) {
        List<FeedbackQuestionDTO> questions = feedbackQuestionService.getFeedbackQuestions(feedbackFormId);
        ApiResponse<List<FeedbackQuestionDTO>> response = new ApiResponse<>("200", "Feedback questions retrieved successfully", questions);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteFeedbackQuestion(@PathVariable("id") Long feedbackQuestionId) {
        feedbackQuestionService.deleteFeedbackQuestion(feedbackQuestionId);
        ApiResponse<Void> response = new ApiResponse<>("200", "Feedback question deleted successfully", null);
        return ResponseEntity.ok(response);
    }

}
