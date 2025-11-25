package com.example.latihanspringboot.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class ApiControllers {

    @GetMapping("/")
    public String index(){
        return "Halo Selamat Datang";
    }
}
