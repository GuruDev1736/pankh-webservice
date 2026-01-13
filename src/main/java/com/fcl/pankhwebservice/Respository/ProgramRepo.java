package com.fcl.pankhwebservice.Respository;

import com.fcl.pankhwebservice.Model.Program;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProgramRepo extends JpaRepository<Program, Long> {

    @Query("""
                SELECT DISTINCT p FROM Program p
                LEFT JOIN p.users u
                WHERE p.isPublic = true OR u.id = :userId
            """)
    List<Program> findProgramsForUser(@Param("userId") Long userId);
}
