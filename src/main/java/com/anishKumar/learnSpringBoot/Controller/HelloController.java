package com.anishKumar.learnSpringBoot.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HelloController {
    @GetMapping("/Hello")
    public String sayHello(){
        return "Hi, This is Anish";
    }
}
