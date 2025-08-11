package com.praveen.finance.repository;

import com.praveen.finance.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    // This interface can be used to define custom query methods for user-related operations
    // For example, you can add methods to find users by name, phone number, etc.
    // Currently, it extends JpaRepository which provides basic CRUD operations
}
