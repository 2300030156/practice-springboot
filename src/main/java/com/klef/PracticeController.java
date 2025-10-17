
package com.klef;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PracticeController {
	
	@GetMapping("/")
	public String home() {
		
		return "Prepare well for ur exam";
	}
	
	@GetMapping("/demo")
	public String demo() {
		
		return "u can do it";
	}
	@GetMapping("/test")
    public String test()
    {
		return "all the best";
    }
}
