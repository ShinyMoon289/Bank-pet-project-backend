package com.example.kursachback2025.Repositories;

import com.example.kursachback2025.Models.Account;
import com.example.kursachback2025.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account,Long> {
	Optional<Account> findByUser(User user);
}
