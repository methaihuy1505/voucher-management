package com.example.voucher_mangement.interfaces.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VoucherResponse {
    private Long id;
    private String code;
    private Long discountPercent;
    private Long quantity;
    private LocalDate expiredDate;
    private String status;
    private LocalDateTime createdAt;
}
