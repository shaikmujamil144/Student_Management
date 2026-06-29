package com.enterprise.studentmanagement.config.seed;

import com.enterprise.studentmanagement.domain.entity.Role;
import com.enterprise.studentmanagement.domain.entity.User;
import com.enterprise.studentmanagement.domain.enums.RoleName;
import com.enterprise.studentmanagement.repository.RoleRepository;
import com.enterprise.studentmanagement.repository.UserRepository;
import java.time.LocalDateTime;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
@SuppressWarnings("null")
public class DataInitializer {

    @Bean
    public CommandLineRunner seedRolesAndAdmin(RoleRepository roleRepository,
                                               UserRepository userRepository,
                                               PasswordEncoder passwordEncoder) {
        return args -> {
            Role adminRole = roleRepository.findByName(RoleName.ROLE_ADMIN)
                    .orElseGet(() -> roleRepository.save(Role.builder().name(RoleName.ROLE_ADMIN).description("System Administrator").build()));
            Role facultyRole = roleRepository.findByName(RoleName.ROLE_FACULTY)
                    .orElseGet(() -> roleRepository.save(Role.builder().name(RoleName.ROLE_FACULTY).description("Faculty Member").build()));
            Role studentRole = roleRepository.findByName(RoleName.ROLE_STUDENT)
                    .orElseGet(() -> roleRepository.save(Role.builder().name(RoleName.ROLE_STUDENT).description("Student User").build()));

            if (!userRepository.existsByEmail("admin@school.edu")) {
                User admin = User.builder()
                        .email("admin@school.edu")
                        .password(passwordEncoder.encode("Admin@12345"))
                        .firstName("System")
                        .lastName("Admin")
                        .phone("9999999999")
                        .enabled(true)
                        .roles(Set.of(adminRole, facultyRole, studentRole))
                        .lastLoginAt(LocalDateTime.now())
                        .build();
                userRepository.save(admin);
            }
        };
    }
}
