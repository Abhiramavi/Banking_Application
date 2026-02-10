package com.Console_Based.Banking_Application.Controllers;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller

public class docu {
    @RequestMapping("/")
    public String doc(){
        return "doc";
    }
}
