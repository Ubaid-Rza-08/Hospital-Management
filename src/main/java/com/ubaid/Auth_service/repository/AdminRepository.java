package com.ubaid.Auth_service.repository;

import com.ubaid.Auth_service.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin,Long> {
}
