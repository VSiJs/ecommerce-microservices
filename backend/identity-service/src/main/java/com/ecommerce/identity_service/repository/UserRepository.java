package com.ecommerce.identity_service.repository;

import com.ecommerce.identity_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Tự động tạo câu lệnh SQL tìm người dùng qua Email
    Optional<User> findByEmail(String email);
}