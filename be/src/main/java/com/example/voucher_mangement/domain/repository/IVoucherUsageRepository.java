package com.example.voucher_mangement.domain.repository;

import com.example.voucher_mangement.domain.model.VoucherUsage;

import java.util.List;

public interface IVoucherUsageRepository {
    VoucherUsage create(VoucherUsage data);
    List<VoucherUsage> getAll();
}
