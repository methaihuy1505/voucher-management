package com.example.voucher_mangement.infrastructure.persistence.repository;

import com.example.voucher_mangement.domain.model.Voucher;
import com.example.voucher_mangement.domain.repository.IVoucherRepository;
import com.example.voucher_mangement.infrastructure.persistence.entity.VoucherDbEntity;
import com.example.voucher_mangement.infrastructure.persistence.mapper.VoucherInfraMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class VoucherRepositoryImpl implements IVoucherRepository {

    private final JpaVoucherRepository repository;
    private final VoucherInfraMapper mapper;
    @Override
    public List<Voucher> getAll() {
        List<Voucher> response=repository.findAll().stream().map(mapper::toDomain).toList();
        return response;
    }

    @Override
    public Voucher getById(Long id) {
        VoucherDbEntity existVoucher=repository.getById(id);
        return mapper.toDomain(existVoucher);
    }

    @Override
    public Voucher create(Voucher data) {
        VoucherDbEntity newVoucher=mapper.toEntity(data);
        return mapper.toDomain(repository.save(newVoucher));
    }

    @Override
    public boolean existsByCode(String code) {
        return repository.existsByCode(code);
    }

    @Override
    public Voucher update(Voucher data) {
        return mapper.toDomain(repository.save(mapper.toEntity(data)));
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<Voucher> findByCodeContainingIgnoreCase(String code) {
        return repository.findByCodeContainingIgnoreCase(code).stream().map(mapper::toDomain).toList();
    }
}
