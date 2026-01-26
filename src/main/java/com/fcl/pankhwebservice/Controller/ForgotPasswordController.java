package com.fcl.pankhwebservice.Controller;

import com.fcl.pankhwebservice.DTO.ApiResponse;
import com.fcl.pankhwebservice.Service.ForgotPasswordService;
import com.fcl.pankhwebservice.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/forgot-password")
public class ForgotPasswordController {

    private final ForgotPasswordService forgotPasswordService;

    public ForgotPasswordController(ForgotPasswordService forgotPasswordService) {
        this.forgotPasswordService = forgotPasswordService;
    }

    @PutMapping("/reset")
    public ResponseEntity<ApiResponse<String>> resetPassword(@RequestParam String mobileNo , @RequestParam String password) {
        forgotPasswordService.resetPassword(mobileNo,password);
        ApiResponse<String> response = new ApiResponse<>("200", "Password reset Successfully", null);
        return ResponseEntity.ok(response);
    }
}
