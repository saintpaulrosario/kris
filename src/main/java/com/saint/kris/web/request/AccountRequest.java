package com.saint.kris.web.request;


import com.saint.kris.model.Principal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AccountRequest {
   // @NotBlank(message = "email is required")
    private Principal email;

    private Principal phone;

   // @NotBlank(message = "secret is required")
    private String secret;
    private String type;
}
