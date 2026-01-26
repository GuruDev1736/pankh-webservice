package com.fcl.pankhwebservice.Service;


import com.fcl.pankhwebservice.DTO.UserDTO;
import com.fcl.pankhwebservice.Model.User;

import java.util.List;

public interface UserService {
    UserDTO createSuperAdmin(UserDTO userDTO);

    UserDTO createStateLevelUser(UserDTO userDTO);

    UserDTO createDistrictLevelUser(UserDTO userDTO);

    UserDTO createTalukaLevelUser(UserDTO userDTO);

    UserDTO createClusterLevelUser(UserDTO userDTO);

    UserDTO createSchoolSuperVisor(UserDTO userDTO);

    UserDTO createSchoolTeacher(UserDTO userDTO);

    UserDTO getUserById(Long userId);

    UserDTO updateUser(Long userId, UserDTO userDTO);

    void deleteUser(Long userId);

    List<UserDTO> getAllUsers();
}
