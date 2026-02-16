package com.milkservice.adapter.rest.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;

public record SendRequest(
		@NotBlank(message = "email must not be blank") 
		@Email(message = "email must be a valid email address")
		String email) {
}
