package com.expensetracker.expensetracker.repository;

import com.expensetracker.expensetracker.entity.Token;
import com.expensetracker.expensetracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TokenRepository extends JpaRepository<Token, Long> {

    List<Token> findByUserAndRevokedFalseOrderByCreatedAtAsc(User user);
}
