package com.awsdeploymentdemo.demoaws.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppController {



    @GetMapping("/getApp")
    public String getName(){



        return "This is aws demo project";
    }
}
