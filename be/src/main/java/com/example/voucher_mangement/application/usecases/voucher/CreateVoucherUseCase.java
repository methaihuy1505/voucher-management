package com.example.voucher_mangement.application.usecases.voucher;

import com.example.voucher_mangement.domain.model.Voucher;
import com.example.voucher_mangement.domain.repository.IVoucherRepository;
import com.example.voucher_mangement.interfaces.dto.request.VoucherCreateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateVoucherUseCase {
    private final IVoucherRepository voucherRepository;
    public Voucher execute(Voucher request){
        if(voucherRepository.existsByCode(request.getCode())){
            throw new IllegalArgumentException("Mã voucher không được trùng!");
        }
        return voucherRepository.create(request);
    }
}
