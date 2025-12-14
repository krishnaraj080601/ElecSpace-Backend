package com.Spring.Ecom1.Controller;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    public String greet(){
        return  "Hello World";
    }

}
