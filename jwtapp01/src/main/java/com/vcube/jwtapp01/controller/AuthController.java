package com.vcube.jwtapp01.controller;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.jwtapp01.model.LoginRequest;
import com.vcube.jwtapp01.utility.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@PostMapping("/login")
	public String login(@RequestBody LoginRequest logReq) {

		if (logReq.getUsername().equals("swamy")
				&& logReq.getPassword().equals("1234")) {
			String token = JwtUtil.generateToken(logReq.getUsername());
			return "JWT Token : "+ token;
		}
//		return "Invalid Credentials";
		return "Invalid Credentials";
	}

}
