package com.example.voucher_mangement.application.usecases.voucher_usage;

import com.example.voucher_mangement.domain.model.Voucher;
import com.example.voucher_mangement.domain.model.VoucherUsage;
import com.example.voucher_mangement.domain.repository.IVoucherRepository;
import com.example.voucher_mangement.domain.repository.IVoucherUsageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateVoucherUsageUseCase {
    private final IVoucherUsageRepository voucherUsageRepository;
    private final IVoucherRepository voucherRepository;
    public VoucherUsage execute(VoucherUsage data){
        Voucher voucher=voucherRepository.getById(data.getVoucher_id());
        if(!voucher.canUse()){
            throw new IllegalArgumentException("Voucher đã không còn sử dụng được!");
        }
        voucher.isUsed();
        voucherRepository.update(voucher);
        return  voucherUsageRepository.create(data);

    }
}
