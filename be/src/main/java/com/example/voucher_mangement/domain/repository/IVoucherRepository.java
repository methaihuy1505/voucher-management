package com.example.voucher_mangement.domain.repository;

import com.example.voucher_mangement.domain.model.Voucher;

import java.util.List;

public interface IVoucherRepository {
    public List<Voucher> getAll();
    public Voucher getById(Long id);
    public Voucher create(Voucher data);
    public boolean existsByCode(String code);
    public Voucher update(Voucher data);
    public void deleteById(Long id);
    public List<Voucher> findByCodeContainingIgnoreCase(String code);
}
