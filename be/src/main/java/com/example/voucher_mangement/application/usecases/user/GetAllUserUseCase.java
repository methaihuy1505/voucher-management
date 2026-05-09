package com.example.voucher_mangement.application.usecases.user;

import com.example.voucher_mangement.domain.model.User;
import com.example.voucher_mangement.domain.repository.IUserRepository;
import com.example.voucher_mangement.interfaces.dto.response.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class GetAllUserUseCase {
    private final IUserRepository userRepository;
    public List<User> execute(){
        return userRepository.getAll();
    }
}
