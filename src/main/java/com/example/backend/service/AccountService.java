package com.example.backend.service;

import jakarta.validation.Valid;

import com.example.backend.dto.request.CreateAccountRequest;
import com.example.backend.dto.response.AccountResponse;

public interface AccountService {
    AccountResponse create(@Valid CreateAccountRequest request);
}
