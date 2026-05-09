package com.example.voucher_mangement.application.usecases.voucher;

import com.example.voucher_mangement.domain.model.Voucher;
import com.example.voucher_mangement.domain.repository.IVoucherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAllVoucherUseCase {
    private final IVoucherRepository voucherRepository;
    public List<Voucher> execute(){
        return voucherRepository.getAll();
    }
}
