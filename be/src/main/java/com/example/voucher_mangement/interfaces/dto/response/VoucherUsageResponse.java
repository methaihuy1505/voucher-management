package com.example.voucher_mangement.interfaces.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VoucherUsageResponse {
    private Long id;
    private Long user_id;
    private Long voucher_id;
    private LocalDateTime usedAt;
}
