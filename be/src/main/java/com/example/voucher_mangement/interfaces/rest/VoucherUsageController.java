package com.example.voucher_mangement.interfaces.rest;

import com.example.voucher_mangement.application.usecases.voucher_usage.CreateVoucherUsageUseCase;
import com.example.voucher_mangement.application.usecases.voucher_usage.GetVoucherUsageHistoryUseCase;
import com.example.voucher_mangement.domain.model.VoucherUsage;
import com.example.voucher_mangement.interfaces.dto.request.VoucherUsageRequest;
import com.example.voucher_mangement.interfaces.dto.response.ApiResponse;
import com.example.voucher_mangement.interfaces.dto.response.VoucherUsageResponse;
import com.example.voucher_mangement.interfaces.mapper.VoucherUsageWebMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/voucher-usages")
@RequiredArgsConstructor
public class VoucherUsageController {
    private final CreateVoucherUsageUseCase createVoucherUsageUseCase;
    private final GetVoucherUsageHistoryUseCase getVoucherUsageHistoryUseCase;
    private final VoucherUsageWebMapper mapper;
    @PostMapping
    public ResponseEntity<ApiResponse<VoucherUsageResponse>> createVoucherUsage(@Valid @RequestBody VoucherUsageRequest request){
        VoucherUsageResponse response= mapper.toResponse(createVoucherUsageUseCase.execute(mapper.toDomain(request)));
        return new ResponseEntity<>(
                ApiResponse.success("Use voucher successfully",response),
                HttpStatus.CREATED
        );
    }
    @GetMapping
    public  ResponseEntity<ApiResponse<List<VoucherUsageResponse>>> getVoucherUsageHistory(){
        List<VoucherUsageResponse> responses=getVoucherUsageHistoryUseCase.execute().stream().map(mapper::toResponse).toList();
        return ResponseEntity.ok(ApiResponse.success("Get voucher usage history successfully",responses));
    }
}
