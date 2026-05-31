package org.springSecurity.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GuiController {
	
	@GetMapping("/home")
	public String getIndex()
	{
		System.out.println("----------------------------");
		return "home";
	}

}
