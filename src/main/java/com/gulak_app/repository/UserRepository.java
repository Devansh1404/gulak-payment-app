package com.gulak_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.gulak_app.entity.User;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
    List<User> findByNameContainingIgnoreCase(String name);
    User findByMobile(String mobile);
    User findByUpiId(String upiId);
    User findByEmailAndPassword(String email, String password);
}