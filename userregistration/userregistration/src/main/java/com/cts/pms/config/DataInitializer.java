package com.cts.pms.config;

import com.cts.pms.entity.Roles;
import com.cts.pms.repository.RolesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RolesRepository rolesRepository;

    @Override
    public void run(String... args) throws Exception {
        // Initialize default roles if they don't exist
        if (rolesRepository.findByName("USER").isEmpty()) {
            Roles userRole = new Roles();
            userRole.setName("USER");
            rolesRepository.save(userRole);
        }

        if (rolesRepository.findByName("ADMIN").isEmpty()) {
            Roles adminRole = new Roles();
            adminRole.setName("ADMIN");
            rolesRepository.save(adminRole);
        }
    }
}