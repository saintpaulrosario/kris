package com.saint.kris.web.api;

import com.saint.kris.web.request.AccountRequest;
import com.saint.kris.web.request.AuthenticateRequest;
import com.saint.kris.web.response.AccountResponse;
import com.saint.kris.web.response.ApiResult;
import org.springframework.http.ResponseEntity;

import java.util.UUID;

public abstract class UserApi {
    public abstract ResponseEntity<ApiResult<AccountResponse>> create(AccountRequest request);

    public abstract ResponseEntity<ApiResult<AccountResponse>> me();
    public abstract ResponseEntity<ApiResult<AccountResponse>> account(String alias);

    public abstract ResponseEntity<ApiResult<AccountResponse>> authenticate(AuthenticateRequest request);
}
