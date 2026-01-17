package com.fcl.pankhwebservice.DTO;

import com.fcl.pankhwebservice.Model.Program;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FeedbackFormDTO {

    private Long id;
    private String title;
    private boolean active = true;
}
