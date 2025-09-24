package com.example.service;

import com.example.entity.UserPratham;
import com.example.repository.UserPrathamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserPrathamService {
    @Autowired
    private UserPrathamRepository userPrathamRepository;

    public UserPratham addUserSp(UserPratham userSp) {
        return userPrathamRepository.save(userSp);
    }

    public Optional<UserPratham> getUserByIdSp(Long idSp) {
        return userPrathamRepository.findById(idSp);
    }
}
