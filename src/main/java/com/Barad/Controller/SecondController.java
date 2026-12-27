package com.Barad.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SecondController {

	 @RequestMapping("hello")
	    public String home() 
	    {
	        return "hello i am working";
	    }
}
