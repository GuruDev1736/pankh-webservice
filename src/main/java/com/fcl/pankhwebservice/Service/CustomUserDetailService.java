package com.fcl.pankhwebservice.Service;

import com.fcl.pankhwebservice.Model.Role;
import com.fcl.pankhwebservice.Model.User;
import com.fcl.pankhwebservice.Respository.UserRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailService implements UserDetailsService {

    private static final Logger logger = LoggerFactory.getLogger(CustomUserDetailService.class);

    private final UserRepo userRepo;

    public CustomUserDetailService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserDetails userDetails = loadUserDetails(username);
        if (userDetails == null) {
            logger.warn("User not found with mobile number: {}", username);
            throw new UsernameNotFoundException("User not found with mobile number: " + username);
        }
        return userDetails;
    }

    private UserDetails loadUserDetails(String mobileNumber) {
        // Try to find by mobile number in User table
        User user = userRepo.findByMobileNumber(mobileNumber).orElse(null);
        if (user != null) {
            return createUserDetails(user.getMobileNumber(), user.getPassword(), user.getRoles());
        }

        return null;
    }

    private UserDetails createUserDetails(String mobileNumber, String password, Set<Role> roles) {
        Set<GrantedAuthority> authorities = roles.stream()
                .map(role -> new SimpleGrantedAuthority(role.getRoleName()))
                .collect(Collectors.toSet());
        return new org.springframework.security.core.userdetails.User(mobileNumber, password, authorities);
    }
}