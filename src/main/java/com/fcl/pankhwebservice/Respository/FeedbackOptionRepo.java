package com.fcl.pankhwebservice.Respository;

import com.fcl.pankhwebservice.Model.FeedbackOption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface FeedbackOptionRepo extends JpaRepository<FeedbackOption, Long> {

    @Modifying
    @Query("UPDATE FeedbackOption o SET o.active = false WHERE o.question.id = :questionId")
    void deactivateByQuestionId(@Param("questionId") Long questionId);


}
