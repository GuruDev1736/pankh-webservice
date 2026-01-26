package com.fcl.pankhwebservice.ServiceImpl;

import com.fcl.pankhwebservice.DTO.RoleDTO;
import com.fcl.pankhwebservice.Respository.RoleRepo;
import com.fcl.pankhwebservice.Service.RoleService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    private final ModelMapper modelMapper;
    private final RoleRepo roleRepo;

    public RoleServiceImpl(ModelMapper modelMapper, RoleRepo roleRepo) {
        this.modelMapper = modelMapper;
        this.roleRepo = roleRepo;
    }

    @Override
    public List<RoleDTO> getAllRoles() {
        return roleRepo.findAll().stream()
                .map(role -> modelMapper.map(role, RoleDTO.class))
                .toList();
    }
}
