package com.saint.kris.web.controller;

import com.saint.benjamin.common.client.AccountClient;
import com.saint.kris.client.BenjaminClient;
import com.saint.kris.entity.UserAccount;
import com.saint.kris.model.UserAccountModel;
import com.saint.kris.service.UserAccountService;
import com.saint.kris.web.api.UserApi;
import com.saint.kris.web.request.AccountRequest;
import com.saint.kris.web.request.AuthenticateRequest;
import com.saint.kris.web.response.AccountResponse;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("user")
@RequiredArgsConstructor
public class UserAccountController extends UserApi {
    private final BenjaminClient benjaminClient;
    private final UserAccountService accountService;
    private final AccountClient accountClient;



    @GetMapping("me")
    @Override
    public ResponseEntity<ApiResult<AccountResponse>> me() {
        return null;
    }

    @GetMapping("{alias}")
    @Override
    public ResponseEntity<ApiResult<AccountResponse>> account(@PathVariable(name = "alias") String alias) {
        return null;
    }

    @PostMapping("authenticate")
    @Override
    public ResponseEntity<ApiResult<AccountResponse>> authenticate(
          @RequestBody AuthenticateRequest request) {
       ResponseEntity<ApiResult<Map<String,Object>>> clientResponse = benjaminClient.authenticate(null);
       if(HttpStatusCode.valueOf(200).equals(clientResponse.getStatusCode())){
           String principal = (String) clientResponse.getBody().getPayload().get("principal");
           UserAccount account = accountService.fetchByPrincipal(principal).orElseThrow();
       }
        // get accoutnuser details
        return null;
    }

    @PostMapping
    @Override
    public ResponseEntity<ApiResult<AccountResponse>> create(@RequestBody AccountRequest request) {

//        private String secret;
        Map<String,Object> authenticationDetails = new HashMap<>();
        authenticationDetails.put("email",Map.of("primary",true,"text",request.getEmail()));
        authenticationDetails.put("secret",request.getSecret());

        ResponseEntity<Map<String, Object>> clientResponse = benjaminClient.create(authenticationDetails);
        if(HttpStatusCode.valueOf(201).equals(clientResponse.getStatusCode())){
            UserAccountModel accountModel = UserAccountModel.builder().build();
            UserAccount account = accountService.create(accountModel);
        }
        return null;
    }

}
