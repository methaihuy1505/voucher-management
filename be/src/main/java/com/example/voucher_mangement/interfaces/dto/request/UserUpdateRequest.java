package com.example.voucher_mangement.interfaces.dto.request;

import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserUpdateRequest {
    private String fullName;
    @Email(message = "Email không đúng định dạng")
    private String email;
    private String phone;
}
