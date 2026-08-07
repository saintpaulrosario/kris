package com.saint.kris.web.controller;


import com.saint.kris.entity.Account;
import com.saint.kris.service.AccountService;
import com.saint.kris.web.request.AccountRequest;
import com.saint.kris.web.response.AccountResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("account")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService service;
    private final ModelMapper mapper;

    @PostMapping
    public ResponseEntity<AccountResponse> add(@RequestBody @Valid AccountRequest request){
        Account account = service.add(request.getEmail(),request.getEmail(),request.getSecret());
        AccountResponse response = mapper.map(account,AccountResponse.class);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
