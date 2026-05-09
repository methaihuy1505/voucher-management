package com.example.voucher_mangement.interfaces.rest;


import com.example.voucher_mangement.application.usecases.voucher.*;
import com.example.voucher_mangement.domain.model.Voucher;
import com.example.voucher_mangement.interfaces.dto.request.VoucherCreateRequest;
import com.example.voucher_mangement.interfaces.dto.request.VoucherUpdateRequest;
import com.example.voucher_mangement.interfaces.dto.response.ApiResponse;
import com.example.voucher_mangement.interfaces.dto.response.VoucherResponse;
import com.example.voucher_mangement.interfaces.mapper.VoucherWebMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vouchers")
@RequiredArgsConstructor
public class VoucherController {
    private final GetAllVoucherUseCase getAllVoucherUseCase;
    private final CreateVoucherUseCase createVoucherUseCase;
    private final UpdateVoucherUseCase updateVoucherUseCase;
    private final DeleteVoucherUseCase deleteVoucherUseCase;
    private final GetVoucherOptionsUseCase getVoucherOptionsUseCase;
    private final VoucherWebMapper mapper;
    @GetMapping
    public ResponseEntity<ApiResponse<List<VoucherResponse>>> getAllVouchers(){
        List<VoucherResponse> responses=getAllVoucherUseCase.execute().stream().map(mapper::toResponse).toList();
        return ResponseEntity.ok(ApiResponse.success("Get vouchers successfully",responses));
    }
    @PostMapping
    public ResponseEntity<ApiResponse<VoucherResponse>> createVoucher(@Valid @RequestBody VoucherCreateRequest request){
        VoucherResponse response=mapper.toResponse(createVoucherUseCase.execute(mapper.toDomain(request)));
        return new ResponseEntity<>(
                ApiResponse.success("Create voucher successfully",response),
                HttpStatus.CREATED
        );
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<VoucherResponse>> updateVoucher(@PathVariable Long id,@Valid @RequestBody VoucherUpdateRequest request){
        VoucherResponse response=mapper.toResponse(updateVoucherUseCase.execute(id,mapper.toDomain(request)));
        return ResponseEntity.ok(ApiResponse.success("Update voucher successfully",response));

    }
    @DeleteMapping("{id}")
    public  ResponseEntity<ApiResponse<Void>> deleteVoucher(@PathVariable Long id){
        deleteVoucherUseCase.execute(id);
        return ResponseEntity.ok(ApiResponse.success("Delete voucher successfully",null));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<VoucherResponse>>> search(@RequestParam String code) {
        List<VoucherResponse> response = getVoucherOptionsUseCase.execute(code).stream().map(mapper::toResponse).toList();
        return ResponseEntity.ok(ApiResponse.success("Search vouchers successfully", response));
    }
}
