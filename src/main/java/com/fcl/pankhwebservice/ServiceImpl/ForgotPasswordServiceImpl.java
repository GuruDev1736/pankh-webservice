package com.fcl.pankhwebservice.ServiceImpl;

import com.fcl.pankhwebservice.Exception.ResourceNotFoundException;
import com.fcl.pankhwebservice.Model.User;
import com.fcl.pankhwebservice.Respository.UserRepo;
import com.fcl.pankhwebservice.Service.ForgotPasswordService;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;

@Service
public class ForgotPasswordServiceImpl implements ForgotPasswordService {

    private final UserRepo userRepo;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;

    public ForgotPasswordServiceImpl(UserRepo userRepo, ModelMapper modelMapper, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.modelMapper = modelMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void resetPassword(String mobileNo , String password) {
        User user = userRepo.findByMobileNumber(mobileNo)
                .orElseThrow(() -> new ResourceNotFoundException("User", "mobileNo", 0));
        user.setPassword(passwordEncoder.encode(password));
        userRepo.save(user);
    }
}
