package com.milkservice.adapter.rest.exception;

public enum ErrorCode {

    USER_ALREADY_EXISTS,
    USER_NOT_FOUND,

    INVALID_CREDENTIALS,
    UNAUTHORIZED,

    OTP_EXPIRED,
    OTP_INVALID,
    OTP_ATTEMPTS_EXCEEDED,

    EMAIL_SEND_FAILED,

    VALIDATION_FAILED,
    INTERNAL_ERROR
}
