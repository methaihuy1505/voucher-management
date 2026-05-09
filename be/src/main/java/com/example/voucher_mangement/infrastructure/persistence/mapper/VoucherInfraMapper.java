package com.example.voucher_mangement.infrastructure.persistence.mapper;

import com.example.voucher_mangement.domain.model.Voucher;
import com.example.voucher_mangement.infrastructure.persistence.entity.VoucherDbEntity;
import org.mapstruct.Mapper;

@Mapper (componentModel = "spring")
public interface VoucherInfraMapper {

     Voucher toDomain(VoucherDbEntity entity);
     VoucherDbEntity toEntity(Voucher domain);
}
