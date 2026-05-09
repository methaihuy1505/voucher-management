package com.example.voucher_mangement.infrastructure.persistence.entity;

import com.example.voucher_mangement.infrastructure.persistence.enums.VoucherStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Table(name="vouchers")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VoucherDbEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 50,nullable = false)
    private String code;
    @Column(name="discount_percent",nullable = false)
    private Long discountPercent;
    @Column(nullable = false)
    private Long quantity;
    @Column(nullable = false)
    private LocalDate expiredDate;
    @Enumerated(EnumType.STRING)
    private VoucherStatus status;
    @Column(name="created_at",updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    protected void onCreate(){
        createdAt=LocalDateTime.now();
    }
}
