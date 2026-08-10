package edu.cjc.sms.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentController {
	
	@GetMapping("/")
	public String defaultPage() {
		
		
		return "login";
	}

}
