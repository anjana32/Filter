package com.project.kodnest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/api")
public class Resource1Controller {
	
	@RequestMapping("/res1")
	@ResponseBody
	public String resource1(@RequestParam("name") String name) {
		return "Hello "+ name;
	}

}
