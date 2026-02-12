package com.demo.git;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GitController {

    @GetMapping("/api/test")
    public String test(){
        return "Welcome to Mysore";
    }
}
