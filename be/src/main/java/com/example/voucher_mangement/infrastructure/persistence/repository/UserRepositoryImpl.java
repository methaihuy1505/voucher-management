package com.example.voucher_mangement.infrastructure.persistence.repository;

import com.example.voucher_mangement.domain.model.User;
import com.example.voucher_mangement.domain.repository.IUserRepository;
import com.example.voucher_mangement.infrastructure.persistence.entity.UserDbEntity;
import com.example.voucher_mangement.infrastructure.persistence.mapper.UserInfraMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements IUserRepository {
    private final JpaUserRepository repository;
    private final UserInfraMapper mapper;
    @Override
    public List<User> getAll() {
        return repository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public User create(User data) {
        UserDbEntity newUser=mapper.toEntity(data);
        User response=mapper.toDomain(repository.save(newUser));
        return response;
    }

    @Override
    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

}
