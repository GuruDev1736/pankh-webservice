package com.fcl.pankhwebservice;

import com.fcl.pankhwebservice.Constant.Constants;
import com.fcl.pankhwebservice.Model.Role;
import com.fcl.pankhwebservice.Respository.RoleRepo;
import org.modelmapper.ModelMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class PankhWebserviceApplication implements CommandLineRunner {

    private final RoleRepo roleRepo;

    public PankhWebserviceApplication(RoleRepo roleRepo) {
        this.roleRepo = roleRepo;
    }

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }


    public static void main(String[] args) {
        SpringApplication.run(PankhWebserviceApplication.class, args);
    }


    @Override
    public void run(String... args) throws Exception {
        try {
            Role masterAdmin = new Role();
            masterAdmin.setId(Constants.ROLE_SUPER_ADMIN);
            masterAdmin.setRoleName(Constants.ROLE_SUPER_ADMIN_NAME);

            Role state = new Role();
            state.setId(Constants.ROLE_STATE);
            state.setRoleName(Constants.ROLE_STATE_LEVEL);

            Role district = new Role();
            district.setId(Constants.ROLE_DISTRICT);
            district.setRoleName(Constants.ROLE_DISTRICT_LEVEL);

            Role taluka = new Role();
            taluka.setId(Constants.ROLE_TALUKA);
            taluka.setRoleName(Constants.ROLE_TALUKA_LEVEL);

            Role cluster = new Role();
            cluster.setId(Constants.ROLE_CLUSTER);
            cluster.setRoleName(Constants.ROLE_CLUSTER_LEVEL);

            Role schoolSupervisor = new Role();
            schoolSupervisor.setId(Constants.ROLE_SCHOOL_SUPERVISOR);
            schoolSupervisor.setRoleName(Constants.ROLE_SCHOOL_SUPERVISOR_NAME);

            Role schoolTeacher = new Role();
            schoolTeacher.setId(Constants.ROLE_SCHOOL_TEACHER);
            schoolTeacher.setRoleName(Constants.ROLE_SCHOOL_TEACHER_NAME);

            List<Role> roles = List.of(masterAdmin, state, district, taluka, cluster, schoolSupervisor, schoolTeacher);
            roleRepo.saveAll(roles);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
