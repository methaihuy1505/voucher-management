package com.example.voucher_mangement.application.usecases.voucher;

import com.example.voucher_mangement.domain.repository.IVoucherRepository;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteVoucherUseCase {
    private final IVoucherRepository voucherRepository;
    public void execute(Long id){
        voucherRepository.deleteById(id);
    }

}
