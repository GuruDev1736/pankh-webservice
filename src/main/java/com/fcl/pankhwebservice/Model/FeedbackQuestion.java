package com.fcl.pankhwebservice.Model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "feedback_questions")
public class FeedbackQuestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private FeedbackForm form;

    private String questionText;

    @Enumerated(EnumType.STRING)
    private QuestionType questionType;

    // Self reference (Parent Question)
    @ManyToOne
    @JoinColumn(name = "parent_question_id")
    private FeedbackQuestion parentQuestion;

    // Trigger condition
    @ManyToOne
    @JoinColumn(name = "trigger_option_id")
    private FeedbackOption triggerOption;

    private Integer orderNo;
    private boolean active;

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL)
    private Set<FeedbackOption> options;

    @OneToMany(mappedBy = "parentQuestion")
    private Set<FeedbackQuestion> subQuestions;


    public enum QuestionType {
        YES_NO,
        MCQ,
        RATING,
        TEXT
    }
}
