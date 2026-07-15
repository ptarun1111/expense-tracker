package com.tarunpathak.expense_tracker.repository;

import com.tarunpathak.expense_tracker.dto.user.UserRequestDto;
import com.tarunpathak.expense_tracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    public User findByEmail(String email);
}
