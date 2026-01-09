package com.fcl.pankhwebservice.DTO;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class JWTResponse {
    private String token;
    private Long userId;
    private String mobileNumber;
    private String email;
    private String firstName;
    private String lastName;
    private String middleName;
    private String userRole;
}
