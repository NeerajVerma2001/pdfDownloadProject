package com.example.fileExport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.fileExport.dto.Users;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {

}
