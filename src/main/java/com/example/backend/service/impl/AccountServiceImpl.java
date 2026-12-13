package com.example.backend.service.impl;

import org.springframework.stereotype.Service;

import com.example.backend.dto.request.CreateAccountRequest;
import com.example.backend.dto.response.AccountResponse;
import com.example.backend.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService {
    @Override
    public AccountResponse create(CreateAccountRequest request) {
        return null;
    }
}
