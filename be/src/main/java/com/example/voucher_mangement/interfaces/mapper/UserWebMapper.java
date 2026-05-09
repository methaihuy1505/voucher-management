package com.example.voucher_mangement.interfaces.mapper;

import com.example.voucher_mangement.domain.model.User;
import com.example.voucher_mangement.interfaces.dto.request.UserCreateRequest;
import com.example.voucher_mangement.interfaces.dto.request.UserUpdateRequest;
import com.example.voucher_mangement.interfaces.dto.response.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserWebMapper {
    User toDomain(UserCreateRequest request);
    User toDomain(UserUpdateRequest request,@MappingTarget User existingUser);
    UserResponse toResponse(User domain);
}
