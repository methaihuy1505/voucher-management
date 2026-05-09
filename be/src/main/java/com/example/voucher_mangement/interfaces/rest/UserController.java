package com.example.voucher_mangement.interfaces.rest;

import com.example.voucher_mangement.application.usecases.user.CreateUserUseCase;
import com.example.voucher_mangement.application.usecases.user.GetAllUserUseCase;
import com.example.voucher_mangement.domain.model.User;
import com.example.voucher_mangement.interfaces.dto.request.UserCreateRequest;
import com.example.voucher_mangement.interfaces.dto.response.ApiResponse;
import com.example.voucher_mangement.interfaces.dto.response.UserResponse;
import com.example.voucher_mangement.interfaces.mapper.UserWebMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final GetAllUserUseCase getAllUserUseCase;
    private final CreateUserUseCase createUserUseCase;
    private final UserWebMapper mapper;
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUser(){
        List<UserResponse> response=getAllUserUseCase.execute().stream().map(mapper::toResponse).toList();
        return ResponseEntity.ok(ApiResponse.success("Get users successfully",response));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> createUser(@Valid @RequestBody UserCreateRequest request){
        User newUser= mapper.toDomain(request);
        UserResponse response=mapper.toResponse(createUserUseCase.execute(newUser));
        return new ResponseEntity<>(
                ApiResponse.success("Create user successfully",response),
                HttpStatus.CREATED
        );
    }
}
