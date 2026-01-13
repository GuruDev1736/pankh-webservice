package com.fcl.pankhwebservice.Controller;

import com.fcl.pankhwebservice.DTO.ApiResponse;
import com.fcl.pankhwebservice.DTO.ProgramDTO;
import com.fcl.pankhwebservice.Service.ProgramService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/programs")
public class ProgramController {

    private final ProgramService programService;


    public ProgramController(ProgramService programService) {
        this.programService = programService;
    }


    @PostMapping("/create")
    public ResponseEntity<ApiResponse<ProgramDTO>> createProgram(@RequestBody ProgramDTO programDTO) {
        return ResponseEntity.ok(new ApiResponse<>("200", "Program Created Successfully", programService.createProgram(programDTO)));
    }

    @PutMapping("/assign")
    public ResponseEntity<ApiResponse<String>> assignUserToProgram(@RequestParam Long programId, @RequestParam Long userId) {
        programService.assignProgramToUser(programId, userId);
        return ResponseEntity.ok(new ApiResponse<>("200", "Program Assigned Successfully", ""));
    }

    @PutMapping("/unassign")
    public ResponseEntity<ApiResponse<String>> unassignUserToProgram(@RequestParam Long programId, @RequestParam Long userId) {
        programService.unassignProgramFromUser(programId, userId);
        return ResponseEntity.ok(new ApiResponse<>("200", "Program Unassigned Successfully", ""));
    }

    @GetMapping("/getProgramsForUser")
    public ResponseEntity<ApiResponse<List<ProgramDTO>>> getProgramsForUser(@RequestBody Long userId) {
        return ResponseEntity.ok(new ApiResponse<>("200", "Program Created Successfully", programService.getProgramsForUser(userId)));
    }

    @GetMapping("/getAllPrograms")
    public ResponseEntity<ApiResponse<List<ProgramDTO>>> getAllPrograms() {
        return ResponseEntity.ok(new ApiResponse<>("200", "Program Fetched Successfully", programService.getAllPrograms()));
    }

    @GetMapping("/getProgramById")
    public ResponseEntity<ApiResponse<ProgramDTO>> getProgramById(@RequestParam Long programId) {
        return ResponseEntity.ok(new ApiResponse<>("200", "Program Fetched Successfully", programService.getProgramById(programId)));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<ProgramDTO>> updateProgram(@RequestBody ProgramDTO programDTO, @PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse<>("200", "Program Updated Successfully", programService.updateProgram(id, programDTO)));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<String>> deleteProgram(@PathVariable Long id) {
        programService.deleteProgram(id);
        return ResponseEntity.ok(new ApiResponse<>("200", "Program Deleted Successfully", ""));
    }

}
