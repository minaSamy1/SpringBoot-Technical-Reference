package com.example.ApplicationA;

import com.example.ApplicationB.ControllerB;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
//import com.example.ApplicationB.ControllerB;
//import com.example.ApplicationB.ApiAuthFilter;
//@ComponentScan({"com.example.ApplicationB.ApiAuthFilter"})
//@ComponentScan({"com.example.ApplicationB.DispatcherFilter"})
@ComponentScan({"com.example.ApplicationB"})
@RestController
@RequestMapping(value = "/ControllerA")
public class ControllerA {

    @Autowired
    private ControllerB cc;


    @GetMapping("/getA")
    public String getA()
    {

        return " Welcome From A";

    }
}
