package com.joshua.springboot_tutorials;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/Home")
    public String Hello(){
        return "Hello";
    }

    @GetMapping("/Hello/{name}")
    public String hello(@PathVariable String name){
        return "Hello" + " " + name;
    }

    @GetMapping("/Hello")
    public String hello(){
        return "Hello stranger";
    }
}
