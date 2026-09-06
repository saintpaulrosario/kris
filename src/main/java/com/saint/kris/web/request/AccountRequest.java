package com.saint.kris.web.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AccountRequest {


    @Email(message = "not valid email")
    private String email;

    private String phone;

    @NotBlank(message = "secret must not be blank")
    private String secret;

    @NotBlank(message = "name must not be blank")
    private String name;


    @NotBlank(message = "alias must not be blank")
    private String alias;
}
