package com.example.voucher_mangement.infrastructure.persistence.repository;

import com.example.voucher_mangement.domain.model.VoucherUsage;
import com.example.voucher_mangement.domain.repository.IVoucherUsageRepository;
import com.example.voucher_mangement.infrastructure.persistence.mapper.VoucherUsageInfraMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class VoucherUsageRepositoryImpl implements IVoucherUsageRepository {
    private final JpaVoucherUsageRepository repository;
    private final VoucherUsageInfraMapper mapper;
    @Override
    public VoucherUsage create(VoucherUsage data) {
        return mapper.toDomain(repository.save(mapper.toEntity(data)));
    }

    @Override
    public List<VoucherUsage> getAll() {
        return repository.findAll().stream().map(mapper::toDomain).toList();
    }
}
