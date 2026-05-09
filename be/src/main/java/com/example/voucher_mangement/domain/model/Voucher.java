package com.example.voucher_mangement.domain.model;

import com.example.voucher_mangement.infrastructure.persistence.enums.VoucherStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Voucher {
    private Long id;
    private String code;
    private Long discountPercent;
    private Long quantity;
    private LocalDate expiredDate;
    private String status;
    private LocalDateTime createdAt;

    public void mergeUpdateData(Voucher updateData) {
        if (updateData.getDiscountPercent() != null) {
            this.discountPercent = updateData.getDiscountPercent();
        }
        if (updateData.getQuantity() != null) {
            this.quantity = updateData.getQuantity();
        }
        if (updateData.getExpiredDate() != null) {
            this.expiredDate = updateData.getExpiredDate();
        }
        if (updateData.getStatus() != null) {
            this.status = updateData.getStatus();
        }
    }

    public boolean canUse(){
        if(this.getQuantity()==0){
            return false;
        }
        if (this.expiredDate.isBefore(LocalDate.now())){
            return false;
        }
        if(this.getStatus()=="INACTIVE"){
            return false;
        }
        return true;
    }
    public void isUsed(){
        this.setQuantity(this.getQuantity()-1);
    }
}
