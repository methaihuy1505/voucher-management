package com.example.voucher_mangement.application.usecases.voucher;

import com.example.voucher_mangement.domain.model.Voucher;
import com.example.voucher_mangement.domain.repository.IVoucherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateVoucherUseCase {
    private final IVoucherRepository voucherRepository;
    public Voucher execute(Long id, Voucher data){
        Voucher existVoucher=voucherRepository.getById(id);
        if(existVoucher==null){
            throw new IllegalArgumentException("Voucher không tồn tại!");
        }
        existVoucher.mergeUpdateData(data);
        return voucherRepository.update(existVoucher);
    }

}
