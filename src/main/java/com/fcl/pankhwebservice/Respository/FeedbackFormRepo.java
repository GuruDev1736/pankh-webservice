package com.fcl.pankhwebservice.Respository;

import com.fcl.pankhwebservice.Model.FeedbackForm;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FeedbackFormRepo extends JpaRepository<FeedbackForm, Long> {

    List<FeedbackForm> findAllByProgramId(Long programId);

}
