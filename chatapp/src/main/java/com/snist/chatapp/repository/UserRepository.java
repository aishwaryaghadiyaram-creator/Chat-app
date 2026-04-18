package com.snist.chatapp.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.snist.chatapp.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

}