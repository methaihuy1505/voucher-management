package com.example.voucher_mangement.infrastructure.persistence.mapper;

import com.example.voucher_mangement.domain.model.VoucherUsage;
import com.example.voucher_mangement.infrastructure.persistence.entity.VoucherDbEntity;
import com.example.voucher_mangement.infrastructure.persistence.entity.VoucherUsageDbEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VoucherUsageInfraMapper {
    @Mapping(source = "user.id",target = "user_id")
    @Mapping(source = "voucher.id",target = "voucher_id")
    VoucherUsage toDomain(VoucherUsageDbEntity entity);
    @Mapping(source = "user_id",target = "user.id")
    @Mapping(source = "voucher_id",target = "voucher.id")
    VoucherUsageDbEntity toEntity(VoucherUsage domain);
}
