package com.fcl.pankhwebservice.ServiceImpl;

import com.fcl.pankhwebservice.Constant.Constants;
import com.fcl.pankhwebservice.DTO.UserDTO;
import com.fcl.pankhwebservice.Exception.ErrorException;
import com.fcl.pankhwebservice.Exception.ResourceNotFoundException;
import com.fcl.pankhwebservice.Model.Role;
import com.fcl.pankhwebservice.Model.User;
import com.fcl.pankhwebservice.Respository.RoleRepo;
import com.fcl.pankhwebservice.Respository.UserRepo;
import com.fcl.pankhwebservice.Service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepo roleRepo;

    public UserServiceImpl(UserRepo userRepo, ModelMapper modelMapper, PasswordEncoder passwordEncoder, RoleRepo roleRepo) {
        this.userRepo = userRepo;
        this.modelMapper = modelMapper;
        this.passwordEncoder = passwordEncoder;
        this.roleRepo = roleRepo;
    }

    @Override
    public UserDTO createSuperAdmin(UserDTO userDTO) {
        User user = modelMapper.map(userDTO, User.class);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Role role = roleRepo.findById(Constants.ROLE_ADMIN).orElseThrow(() -> new ResourceNotFoundException("Role", "id", Constants.ROLE_ADMIN));
        user.getRoles().add(role);
        User savedUser = userRepo.save(user);
        return modelMapper.map(savedUser, UserDTO.class);
    }

    @Override
    public UserDTO createStateLevelUser(UserDTO userDTO) {
        User user = modelMapper.map(userDTO, User.class);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Role role = roleRepo.findById(Constants.ROLE_STATE).orElseThrow(() -> new ResourceNotFoundException("Role", "id", Constants.ROLE_STATE));
        user.getRoles().add(role);
        User savedUser = userRepo.save(user);
        return modelMapper.map(savedUser, UserDTO.class);
    }

    @Override
    public UserDTO createDistrictLevelUser(UserDTO userDTO) {
        User user = modelMapper.map(userDTO, User.class);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Role role = roleRepo.findById(Constants.ROLE_DISTRICT).orElseThrow(() -> new ResourceNotFoundException("Role", "id", Constants.ROLE_DISTRICT));
        user.getRoles().add(role);
        User savedUser = userRepo.save(user);
        return modelMapper.map(savedUser, UserDTO.class);
    }

    @Override
    public UserDTO createTalukaLevelUser(UserDTO userDTO) {
        User user = modelMapper.map(userDTO, User.class);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Role role = roleRepo.findById(Constants.ROLE_TALUKA).orElseThrow(() -> new ResourceNotFoundException("Role", "id", Constants.ROLE_TALUKA));
        user.getRoles().add(role);
        User savedUser = userRepo.save(user);
        return modelMapper.map(savedUser, UserDTO.class);
    }

    @Override
    public UserDTO createClusterLevelUser(UserDTO userDTO) {
        User user = modelMapper.map(userDTO, User.class);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Role role = roleRepo.findById(Constants.ROLE_CLUSTER).orElseThrow(() -> new ResourceNotFoundException("Role", "id", Constants.ROLE_CLUSTER));
        user.getRoles().add(role);
        User savedUser = userRepo.save(user);
        return modelMapper.map(savedUser, UserDTO.class);
    }

    @Override
    public UserDTO createSchoolSuperVisor(UserDTO userDTO) {
        User user = modelMapper.map(userDTO, User.class);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Role role = roleRepo.findById(Constants.ROLE_SCHOOL_SUPERVISOR).orElseThrow(() -> new ResourceNotFoundException("Role", "id", Constants.ROLE_SCHOOL_SUPERVISOR));
        user.getRoles().add(role);
        User savedUser = userRepo.save(user);
        return modelMapper.map(savedUser, UserDTO.class);
    }

    @Override
    public UserDTO createSchoolTeacher(UserDTO userDTO) {
        User user = modelMapper.map(userDTO, User.class);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Role role = roleRepo.findById(Constants.ROLE_SCHOOL_TEACHER).orElseThrow(() -> new ResourceNotFoundException("Role", "id", Constants.ROLE_SCHOOL_TEACHER));
        user.getRoles().add(role);
        User savedUser = userRepo.save(user);
        return modelMapper.map(savedUser, UserDTO.class);
    }

    @Override
    public UserDTO getUserById(Long userId) {
        User user = userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
        return modelMapper.map(user, UserDTO.class);
    }


    @Override
    public UserDTO updateUser(Long userId, UserDTO userDTO) {
        User user = userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
        user.setFirstName(userDTO.getFirstName());
        user.setLastName(userDTO.getLastName());
        user.setMiddleName(userDTO.getMiddleName());
        user.setEmail(userDTO.getEmail());
        User updatedUser = userRepo.save(user);
        return modelMapper.map(updatedUser, UserDTO.class);
    }

    @Transactional
    @Override
    public void deleteUser(Long userId) {
        try {
            User user = userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
            user.setRoles(null);
            user.setPrograms(null);
            userRepo.save(user);
            userRepo.delete(user);
        } catch (DataIntegrityViolationException ex) {
            throw new ErrorException("User cannot be deleted because Entity are linked to this user.");
        }
    }

    @Override
    public List<UserDTO> getAllUsers() {
        List<User> users = userRepo.findAll();
        return users.stream().map(user -> modelMapper.map(user, UserDTO.class)).toList();
    }
}
