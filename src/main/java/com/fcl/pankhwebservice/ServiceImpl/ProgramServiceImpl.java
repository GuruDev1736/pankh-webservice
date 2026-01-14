package com.fcl.pankhwebservice.ServiceImpl;

import com.fcl.pankhwebservice.DTO.ProgramDTO;
import com.fcl.pankhwebservice.Exception.ErrorException;
import com.fcl.pankhwebservice.Exception.ResourceNotFoundException;
import com.fcl.pankhwebservice.Model.Program;
import com.fcl.pankhwebservice.Model.User;
import com.fcl.pankhwebservice.Respository.ProgramRepo;
import com.fcl.pankhwebservice.Respository.UserRepo;
import com.fcl.pankhwebservice.Service.ProgramService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.ModelMap;

import java.util.List;

@Service
public class ProgramServiceImpl implements ProgramService {

    private final ModelMapper modelMapper;
    private final ProgramRepo programRepo;
    private final UserRepo userRepo;

    public ProgramServiceImpl(ModelMapper modelMapper, ProgramRepo programRepo, UserRepo userRepo) {
        this.modelMapper = modelMapper;
        this.programRepo = programRepo;
        this.userRepo = userRepo;
    }

    @Override
    public ProgramDTO createProgram(ProgramDTO programDTO) {
        Program program = modelMapper.map(programDTO, Program.class);
        Program savedProgram = programRepo.save(program);
        return modelMapper.map(savedProgram, ProgramDTO.class);
    }

    @Override
    public void assignProgramToUser(Long programId, Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        Program program = programRepo.findById(programId)
                .orElseThrow(() -> new ResourceNotFoundException("Program", "id", programId));

        if (program.getIsPublic()) {
            throw new ErrorException("Public programs do not require assignment");
        }

        if (user.getPrograms().contains(program)) {
            throw new ErrorException("Program already assigned to user");
        }

        user.getPrograms().add(program);
        program.getUsers().add(user);

        userRepo.save(user);
    }

    @Override
    public void unassignProgramFromUser(Long programId, Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        Program program = programRepo.findById(programId)
                .orElseThrow(() -> new ResourceNotFoundException("Program", "id", programId));

        if (!user.getPrograms().contains(program)) {
            throw new ErrorException("Program is not assigned to user");
        }

        user.getPrograms().remove(program);
        program.getUsers().remove(user);

        userRepo.save(user);
    }

    @Override
    public List<ProgramDTO> getProgramsForUser(Long userId) {
        List<Program> programs = programRepo.findProgramsForUser(userId);
        return programs.stream()
                .map(program -> modelMapper.map(program, ProgramDTO.class))
                .toList();
    }

    @Override
    public List<ProgramDTO> getAllPrograms() {
        List<Program> programs = programRepo.findAll();
        return programs.stream()
                .map(program -> modelMapper.map(program, ProgramDTO.class))
                .toList();
    }

    @Override
    public ProgramDTO getProgramById(Long programId) {
        Program program = programRepo.findById(programId)
                .orElseThrow(() -> new ResourceNotFoundException("Program", "id", programId));
        return modelMapper.map(program, ProgramDTO.class);
    }

    @Override
    public ProgramDTO updateProgram(Long programId, ProgramDTO programDTO) {
        Program existingProgram = programRepo.findById(programId)
                .orElseThrow(() -> new ResourceNotFoundException("Program", "id", programId));
        existingProgram.setProgramName(programDTO.getProgramName());
        existingProgram.setProgramDescription(programDTO.getProgramDescription());
        existingProgram.setIsActive(programDTO.getIsActive());
        existingProgram.setIsPublic(programDTO.getIsPublic());
        Program updatedProgram = programRepo.save(existingProgram);
        return modelMapper.map(updatedProgram, ProgramDTO.class);
    }

    @Override
    @Transactional
    public void deleteProgram(Long programId) {
        Program program = programRepo.findById(programId)
                .orElseThrow(() -> new ResourceNotFoundException("Program", "id", programId));

        for (User user : program.getUsers()) {
            user.getPrograms().remove(program);
        }
        program.getUsers().clear();
        programRepo.delete(program);
    }
}
