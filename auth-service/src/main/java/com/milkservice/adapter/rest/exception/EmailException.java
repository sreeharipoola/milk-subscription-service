package com.milkservice.adapter.rest.exception;

public class EmailException extends BusinessException {

	public EmailException(String message) {
		super(message,ErrorCode.EMAIL_SEND_FAILED);
	}
}
