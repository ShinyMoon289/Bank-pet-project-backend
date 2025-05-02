package com.example.kursachback2025.Repositories;

import com.example.kursachback2025.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
	Optional<User> findByLogin(String login);
}
