package com.example.voucher_mangement.domain.repository;

import com.example.voucher_mangement.domain.model.User;

import java.util.List;

public interface IUserRepository {
    public List<User> getAll();
    public User create(User data);
    boolean existsByEmail(String email);
}
