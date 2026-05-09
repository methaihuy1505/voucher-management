package com.example.voucher_mangement.infrastructure.persistence.repository;


import com.example.voucher_mangement.infrastructure.persistence.entity.UserDbEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaUserRepository extends JpaRepository<UserDbEntity,Long> {
    boolean existsByEmail(String email);
}
