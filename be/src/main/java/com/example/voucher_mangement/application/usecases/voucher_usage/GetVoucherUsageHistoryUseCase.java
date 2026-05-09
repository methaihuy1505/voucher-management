package com.example.voucher_mangement.application.usecases.voucher_usage;

import com.example.voucher_mangement.domain.model.VoucherUsage;
import com.example.voucher_mangement.domain.repository.IVoucherUsageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetVoucherUsageHistoryUseCase {
    private final IVoucherUsageRepository voucherUsageRepository;
    public List<VoucherUsage> execute(){
        return voucherUsageRepository.getAll();
    }
}
