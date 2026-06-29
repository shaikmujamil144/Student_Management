package com.enterprise.studentmanagement.service;

import com.enterprise.studentmanagement.domain.entity.User;
import java.util.Optional;

public interface UserService {
    User save(User user);
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
