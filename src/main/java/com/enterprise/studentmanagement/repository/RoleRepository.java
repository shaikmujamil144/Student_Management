package com.enterprise.studentmanagement.repository;

import com.enterprise.studentmanagement.domain.entity.Role;
import com.enterprise.studentmanagement.domain.enums.RoleName;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleName name);
}
