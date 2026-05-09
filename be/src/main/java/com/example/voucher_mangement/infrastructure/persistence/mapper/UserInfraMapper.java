package com.example.voucher_mangement.infrastructure.persistence.mapper;

import com.example.voucher_mangement.domain.model.User;
import com.example.voucher_mangement.infrastructure.persistence.entity.UserDbEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserInfraMapper {

     UserDbEntity toEntity(User domain);

     User toDomain(UserDbEntity entity);
}
