package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PharmacyController {
    // ssr : Server Side Rendering
    @GetMapping("/ssr")
    public String mainForm(){
        return "main";
    }
}
