package com.fcl.pankhwebservice.DTO;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class JWTRequest {

    private  String mobileNumber ;
    private  String password ;
}
