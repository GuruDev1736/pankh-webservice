package com.fcl.pankhwebservice.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "feedback_form")
public class FeedbackForm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Program program;

    private String title;
    private boolean active;

    @OneToMany(mappedBy = "form", cascade = CascadeType.ALL)
    @OrderBy("orderNo ASC")
    private List<FeedbackQuestion> questions;
}
