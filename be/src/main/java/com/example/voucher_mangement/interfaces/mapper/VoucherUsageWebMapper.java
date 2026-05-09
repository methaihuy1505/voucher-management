package com.example.voucher_mangement.interfaces.mapper;

import com.example.voucher_mangement.domain.model.Voucher;
import com.example.voucher_mangement.domain.model.VoucherUsage;
import com.example.voucher_mangement.interfaces.dto.request.VoucherCreateRequest;
import com.example.voucher_mangement.interfaces.dto.request.VoucherUsageRequest;
import com.example.voucher_mangement.interfaces.dto.response.VoucherResponse;
import com.example.voucher_mangement.interfaces.dto.response.VoucherUsageResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")

public interface VoucherUsageWebMapper {
    VoucherUsage toDomain(VoucherUsageRequest request);
    VoucherUsageResponse toResponse(VoucherUsage domain);
}
