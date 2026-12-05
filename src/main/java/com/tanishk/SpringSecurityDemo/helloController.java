package com.tanishk.SpringSecurityDemo;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class helloController {

    @GetMapping("/hello")
    public String hello(HttpServletRequest request){
        return "Hello" +  request.getSession().getId();
    }

    public String about(HttpServletRequest request){
        return "This is me tanishk" +  request.getSession().getId();
    }

}
