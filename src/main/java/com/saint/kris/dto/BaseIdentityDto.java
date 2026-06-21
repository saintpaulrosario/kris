package com.saint.kris.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class BaseIdentityDto  extends AuditBaseDto{
    private String sku;
    private Integer ordinal;
    private  Integer row;
}
