package com.saint.kris.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum ErrorCodes {
    account_disabled("Your account is disabled. Please contact support."),
    account_locked("Your account is locked. Please contact support."),
    account_expired("Your account is expired. Please update  your subscription."),
    account_credential_expired("Your account is expired. Please update your secret."),
    account_not_verified("Your account needs to be verified. Please check your email."),
    bad_credentials("incorrect authentication credentials.Please verify your principal and secret.");

    private final String value;

}