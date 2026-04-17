package com.kinna.demo.controller;

// HTML include
// import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


// @Controller
@RestController
public class HelloController {
    

    //Annotation (penanda khusus di Java)
    @GetMapping("/page")
    public String hello() {
        return "hello";
    }

}
