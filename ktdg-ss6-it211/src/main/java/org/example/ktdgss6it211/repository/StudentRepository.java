package org.example.ktdgss6it211.repository;

import org.example.ktdgss6it211.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<User, Long> {
}