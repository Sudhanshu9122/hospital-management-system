package com.hms.repo;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.hms.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
