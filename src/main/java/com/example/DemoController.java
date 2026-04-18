package com.example;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController  //@Controller + @ResponseBody
@RequestMapping("/demo")
public class DemoController
{
	  @GetMapping
      public String method1()
      {
    	  System.out.println("GET API invoked!");
    	  return "Request is handled by GET API";
      }
	  @PatchMapping
      public String method2()
      {
    	  System.out.println("Patch API invoked!");
    	  return "Request is handled by PATCH API";
      }	  
	  @PostMapping
      public String method3()
      {
    	  System.out.println("Post API invoked!");
    	  return "Request is handled by Post API";
      }
	  @DeleteMapping
      public String method4()
      {
    	  System.out.println("Delete API invoked!");
    	  return "Request is handled by PATCH API";
      }
	  @PutMapping
      public String method5()
      {
    	  System.out.println("Put API invoked!");
    	  return "Request is handled by Put API";
      }
}

