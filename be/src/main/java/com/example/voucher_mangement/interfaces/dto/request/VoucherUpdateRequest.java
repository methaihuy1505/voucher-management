package com.example.voucher_mangement.interfaces.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VoucherUpdateRequest {
    @Min(value = 1, message = "Giảm giá tối thiểu là 1%")
    @Max(value = 100, message = "Giảm giá tối đa là 100%")
    private Long discountPercent;
    @Min(value = 0, message = "Số lượng phải >= 0")
    private Long quantity;
    @Future(message = "Ngày hết hạn phải lớn hơn ngày hiện tại")
    private LocalDate expiredDate;
    private String status;
}
