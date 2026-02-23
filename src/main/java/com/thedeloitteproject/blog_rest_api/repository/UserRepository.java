package com.thedeloitteproject.blog_rest_api.repository;

import com.thedeloitteproject.blog_rest_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.text.html.Option;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    Optional<User>findByUsernameOrEmail(String usernameOrEmail, String email);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
