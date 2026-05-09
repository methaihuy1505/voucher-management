package com.example.voucher_mangement.domain.model;

import com.example.voucher_mangement.infrastructure.persistence.entity.UserDbEntity;
import com.example.voucher_mangement.infrastructure.persistence.entity.VoucherDbEntity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VoucherUsage {
    private Long id;
    private Long user_id;
    private Long voucher_id;
    private LocalDateTime usedAt;

}
