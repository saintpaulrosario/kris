package com.saint.kris.web.controller;


import com.saint.kris.entity.Account;
import com.saint.kris.model.TokenInput;
import com.saint.kris.service.AccountService;
import com.saint.kris.service.TokenService;
import com.saint.kris.web.request.AuthenticateRequest;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.TokenResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("authentication")
@RequiredArgsConstructor
public class AuthenticationController {
    private final AccountService accountService;
    private final TokenService tokenService;

    @PostMapping
    public ResponseEntity<ApiResult<TokenResponse>> authenticate(@RequestBody @Valid AuthenticateRequest request){
        Authentication authentication = new UsernamePasswordAuthenticationToken(request.getPrincipal(),request.getSecret());
        authentication = accountService.authenticate(authentication);
        Account account = (Account) authentication.getDetails();

        Map<String,Object> claims = new HashMap<>();
        claims.put("email",account.getEmail());
        TokenInput input = TokenInput.builder()
                .issuer("com.saint.benjamin")
                .subject("com.saint.kris")
                .claims(claims)
                .build();
        String accessToken = tokenService.generateAccessToken(input);
        String refreshToken = tokenService.generateRefreshToken(input);


        TokenResponse payload = TokenResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();

        ApiResult<TokenResponse> apiResult = ApiResult.<TokenResponse>builder()
                .payload(payload)
                .build();

        return ResponseEntity.ok(apiResult);
    }
}
