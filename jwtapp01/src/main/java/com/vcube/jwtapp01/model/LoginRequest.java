package com.vcube.jwtapp01.model;

import lombok.Data;

@Data
public class LoginRequest {
	
	private String username;
	private String password;

}
