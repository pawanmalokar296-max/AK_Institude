package com.example.demo.model;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
 
@Component
public class Model {
         
	       @GetMapping("hello")
	        public String m1() {
	        	
			return "Try to first Story";
	        	
	        }
	
}
