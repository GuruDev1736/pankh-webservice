package com.fcl.pankhwebservice.Respository;

import com.fcl.pankhwebservice.Model.FeedbackQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FeedbackQuestionRepo extends JpaRepository<FeedbackQuestion, Long> {

    @Query("""
                SELECT DISTINCT q FROM FeedbackQuestion q
                LEFT JOIN FETCH q.options
                LEFT JOIN FETCH q.subQuestions sq
                WHERE q.form.id = :formId AND q.parentQuestion IS NULL
                ORDER BY q.orderNo
            """)
    List<FeedbackQuestion> findMainQuestions(@Param("formId") Long formId);


    @Modifying
    @Query("UPDATE FeedbackQuestion q SET q.active = false WHERE q.id = :id")
    void deactivate(@Param("id") Long id);


}
