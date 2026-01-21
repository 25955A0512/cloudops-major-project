package com.eshopping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.eshopping.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {
}
