package com.example.voucher_mangement.application.usecases.user;


import com.example.voucher_mangement.domain.model.User;
import com.example.voucher_mangement.domain.repository.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateUserUseCase {
    private final IUserRepository userRepository;
    public User execute(User request){
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email này đã tồn tại!");
        }
        return userRepository.create(request);
    }

}
