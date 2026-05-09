package com.example.voucher_mangement.infrastructure.persistence.entity;


import com.example.voucher_mangement.domain.model.User;
import com.example.voucher_mangement.domain.model.Voucher;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Table(name="voucher_usages")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VoucherUsageDbEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_id")
    private UserDbEntity user;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="voucher_id")
    private VoucherDbEntity voucher;
    @Column(name="used_at",updatable = false)
    private LocalDateTime usedAt;

    @PrePersist
    protected void onCreate(){
        usedAt=LocalDateTime.now();
    }
}
