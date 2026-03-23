package com.kashif.ecommerce.repository;

import com.kashif.ecommerce.domain.entity.User;
import com.kashif.ecommerce.domain.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByRole(Role role);

    User findByRoleAndEmail(Role role, String email);

    User findByEmail(String email);
}
