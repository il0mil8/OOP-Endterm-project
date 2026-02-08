package com.example.As4.repository;

import com.example.As4.model.entity.Camera;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Camera, Long> {
}