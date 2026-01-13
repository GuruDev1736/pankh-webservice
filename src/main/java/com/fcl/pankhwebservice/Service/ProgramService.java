package com.fcl.pankhwebservice.Service;

import com.fcl.pankhwebservice.DTO.ProgramDTO;

import java.util.List;

public interface ProgramService {

    ProgramDTO createProgram(ProgramDTO programDTO);

    void assignProgramToUser(Long programId, Long userId);

    void unassignProgramFromUser(Long programId, Long userId);

    List<ProgramDTO> getProgramsForUser(Long userId);

    List<ProgramDTO> getAllPrograms();

    ProgramDTO getProgramById(Long programId);

    ProgramDTO updateProgram(Long programId, ProgramDTO programDTO);

    void deleteProgram(Long programId);
}
