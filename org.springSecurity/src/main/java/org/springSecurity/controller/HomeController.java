package org.springSecurity.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

	@GetMapping("/hello")
	public String hello()
	{
		System.out.print("=================================");
		return "Welcome to our Application";
	}
}
