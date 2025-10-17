package com.tnsif.UserService.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.UserService.entity.User;

public interface userRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}

