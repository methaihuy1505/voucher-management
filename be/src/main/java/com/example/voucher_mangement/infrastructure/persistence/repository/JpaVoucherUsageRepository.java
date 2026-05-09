package com.example.voucher_mangement.infrastructure.persistence.repository;

import com.example.voucher_mangement.infrastructure.persistence.entity.VoucherUsageDbEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaVoucherUsageRepository extends JpaRepository<VoucherUsageDbEntity,Long> {
}
