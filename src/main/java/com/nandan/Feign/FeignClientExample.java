package com.nandan.Feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "GREET-API")
public interface FeignClientExample {
	
	@GetMapping("/greet")
	public String invoke33Api();

}
