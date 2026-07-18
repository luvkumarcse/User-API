package com.luv.testController;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TestController {
	
	@GetMapping("/greet")
	public String greet() {
		return "You are welcome";
	}

}
