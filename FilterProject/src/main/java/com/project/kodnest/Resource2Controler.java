package com.project.kodnest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/api")
public class Resource2Controler {
	
	@RequestMapping("/res2")
	@ResponseBody
	public String resource2(HttpServletRequest req) {
		String check = (String) req.getAttribute("checked");
		if(check.equals("TRUE")) {
			return "Positive";
		} else {
			return "Negative...Hacker be carefull";
		}
	}

}
