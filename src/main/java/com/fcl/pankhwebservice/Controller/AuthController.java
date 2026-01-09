package com.fcl.pankhwebservice.Controller;

import com.fcl.pankhwebservice.DTO.ApiResponse;
import com.fcl.pankhwebservice.DTO.JWTRequest;
import com.fcl.pankhwebservice.DTO.JWTResponse;
import com.fcl.pankhwebservice.DTO.UserDTO;
import com.fcl.pankhwebservice.Exception.ErrorException;
import com.fcl.pankhwebservice.Model.User;
import com.fcl.pankhwebservice.Respository.UserRepo;
import com.fcl.pankhwebservice.Security.JwtHelper;
import com.fcl.pankhwebservice.Service.UserService;
import jakarta.validation.Valid;
import lombok.Getter;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserDetailsService userDetailsService;
    private final AuthenticationManager manager;
    private final UserService userService;
    private final ModelMapper modelMapper;
    private final UserRepo userRepo;
    private final JwtHelper helper;

    public AuthController(UserDetailsService userDetailsService, AuthenticationManager manager, UserService userService, ModelMapper modelMapper, UserRepo userRepo, JwtHelper helper) {
        this.userDetailsService = userDetailsService;
        this.manager = manager;
        this.userService = userService;
        this.modelMapper = modelMapper;
        this.userRepo = userRepo;
        this.helper = helper;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<JWTResponse>> login(@RequestBody JWTRequest request) {
        this.doAuthenticate(request.getMobileNumber(), request.getPassword());
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getMobileNumber());
        String token = this.helper.generateToken(userDetails);
        JWTResponse response = null;
        Optional<User> userOpt = this.userRepo.findByMobileNumber(userDetails.getUsername());
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            UserDTO userDTO = this.modelMapper.map(user, UserDTO.class);
            response = JWTResponse.builder().token(token).userId(userDTO.getId()).mobileNumber(userDTO.getMobileNumber()).email(userDTO.getEmail()).firstName(userDTO.getFirstName()).lastName(userDTO.getLastName()).middleName(userDTO.getMiddleName()).userRole(userDetails.getAuthorities().stream().map(GrantedAuthority::getAuthority).findFirst().orElse("")).build();
        }
        if (response == null) {
            throw new ErrorException("User authentication failed");
        }
        return new ResponseEntity<>(new ApiResponse<>("200", "User Logged Successfully", response), HttpStatus.OK);
    }


    @PostMapping("/admin/register")
    public ResponseEntity<ApiResponse<UserDTO>> createAdmin(@Valid @RequestBody UserDTO userDTO) {
        UserDTO createdAdmin = this.userService.createSuperAdmin(userDTO);
        return ResponseEntity.ok(new ApiResponse<>("200", "Admin Created Successfully", createdAdmin));
    }

    @PostMapping("/state/register")
    public ResponseEntity<ApiResponse<UserDTO>> createStateLevelUser(@Valid @RequestBody UserDTO userDTO) {
        UserDTO createdUser = this.userService.createStateLevelUser(userDTO);
        return ResponseEntity.ok(new ApiResponse<>("200", "User Created Successfully", createdUser));
    }

    @PostMapping("/district/register")
    public ResponseEntity<ApiResponse<UserDTO>> createDistrictLevelUser(@Valid @RequestBody UserDTO userDTO) {
        UserDTO createdUser = this.userService.createDistrictLevelUser(userDTO);
        return ResponseEntity.ok(new ApiResponse<>("200", "User Created Successfully", createdUser));
    }

    @PostMapping("/taluka/register")
    public ResponseEntity<ApiResponse<UserDTO>> createTalukaLevelUser(@Valid @RequestBody UserDTO userDTO) {
        UserDTO createdUser = this.userService.createTalukaLevelUser(userDTO);
        return ResponseEntity.ok(new ApiResponse<>("200", "User Created Successfully", createdUser));
    }

    @PostMapping("/cluster/register")
    public ResponseEntity<ApiResponse<UserDTO>> createClusterLevelUser(@Valid @RequestBody UserDTO userDTO) {
        UserDTO createdUser = this.userService.createClusterLevelUser(userDTO);
        return ResponseEntity.ok(new ApiResponse<>("200", "User Created Successfully", createdUser));
    }

    @PostMapping("/teacher/register")
    public ResponseEntity<ApiResponse<UserDTO>> createSchoolTeacher(@Valid @RequestBody UserDTO userDTO) {
        UserDTO createdUser = this.userService.createSchoolTeacher(userDTO);
        return ResponseEntity.ok(new ApiResponse<>("200", "User Created Successfully", createdUser));
    }

    @PostMapping("/supervisor/register")
    public ResponseEntity<ApiResponse<UserDTO>> createSchoolSupervisor(@Valid @RequestBody UserDTO userDTO) {
        UserDTO createdUser = this.userService.createSchoolSuperVisor(userDTO);
        return ResponseEntity.ok(new ApiResponse<>("200", "User Created Successfully", createdUser));
    }


    private void doAuthenticate(String mobileNumber, String password) {
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(mobileNumber, password);
        try {
            manager.authenticate(authentication);
        } catch (BadCredentialsException e) {
            throw new ErrorException(" Invalid Mobile Number or Password  !!");
        }
    }

    @ExceptionHandler(BadCredentialsException.class)
    public String exceptionHandler() {
        return "Credentials Invalid !!";
    }
}
