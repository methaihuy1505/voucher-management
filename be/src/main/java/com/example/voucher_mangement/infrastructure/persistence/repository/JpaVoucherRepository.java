package com.example.voucher_mangement.infrastructure.persistence.repository;

import com.example.voucher_mangement.infrastructure.persistence.entity.VoucherDbEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaVoucherRepository extends JpaRepository<VoucherDbEntity,Long> {
     boolean existsByCode(String code);
     List<VoucherDbEntity> findByCodeContainingIgnoreCase(String code);
}
