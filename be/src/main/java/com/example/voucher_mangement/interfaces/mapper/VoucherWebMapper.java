package com.example.voucher_mangement.interfaces.mapper;

import com.example.voucher_mangement.domain.model.Voucher;
import com.example.voucher_mangement.interfaces.dto.request.VoucherCreateRequest;
import com.example.voucher_mangement.interfaces.dto.request.VoucherUpdateRequest;
import com.example.voucher_mangement.interfaces.dto.response.VoucherResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface VoucherWebMapper {
    VoucherResponse toResponse(Voucher domain);
    Voucher toDomain(VoucherCreateRequest request);
    Voucher toDomain(VoucherUpdateRequest request);
}
