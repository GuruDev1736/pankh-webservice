package com.fcl.pankhwebservice.Controller;

import com.fcl.pankhwebservice.DTO.ApiResponse;
import com.fcl.pankhwebservice.DTO.RoleDTO;
import com.fcl.pankhwebservice.Service.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<RoleDTO>>> getAllRoles() {
        List<RoleDTO> roles = roleService.getAllRoles();
        ApiResponse<List<RoleDTO>> response = new ApiResponse<>("200", "Roles retrieved successfully", roles);
        return ResponseEntity.ok(response);
    }
}
