package com.example.meu_primeiro_springboot.controller;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api")
public class HelloController {
	
	@GetMapping("/hello")
	public String hello() {
		return "Olá mundo";
	}

}
