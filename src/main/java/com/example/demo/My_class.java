package com.example.demo;

import org.springframework.data.convert.ReadingConverter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class My_class {

    @GetMapping("/ABC")
    public String sayhello(){
        return "Hello Dulavai";
    }
}
