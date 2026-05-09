package com.example.voucher_mangement.interfaces.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VoucherCreateRequest {
    @NotBlank(message = "Code không được để trống")
    private String code;
    @NotNull(message = "Phần trăm giảm giá không được để trống")
    @Min(value = 1, message = "Giảm giá tối thiểu là 1%")
    @Max(value = 100, message = "Giảm giá tối đa là 100%")
    private Long discountPercent;
    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 0, message = "Số lượng phải >= 0")
    private Long quantity;
    @NotNull(message = "Ngày hết hạn không được để trống")
    @Future(message = "Ngày hết hạn phải lớn hơn ngày hiện tại")
    private LocalDate expiredDate;
    private String status;
}
