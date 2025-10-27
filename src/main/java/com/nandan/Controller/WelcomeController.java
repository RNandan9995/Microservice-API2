package com.nandan.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nandan.Feign.FeignClientExample;

@RestController
public class WelcomeController {

	@Autowired
	private FeignClientExample fce;
	
	@GetMapping("/welcome")
	public String welcomeApi() {

		String invoke = fce.invoke33Api();
		
		return invoke + "Microservice-API-2";
		
	}

}
