package com.saint.kris.model;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class UserAccountModel {
    private String name;
    private String alias;
    private String phone;
    private String email;
    private UUID principal;
}
