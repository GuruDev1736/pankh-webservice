package com.fcl.pankhwebservice.Respository;

import com.fcl.pankhwebservice.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    Optional<User> findByMobileNumber(String mobileNumber);

    @Query("SELECT u FROM User u JOIN u.roles r WHERE r.roleName = :role")
    List<User> findUsersByRole(@Param("role") String role);
}
