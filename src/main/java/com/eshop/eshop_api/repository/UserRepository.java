package com.eshop.eshop_api.repository;

import com.eshop.eshop_api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {}

