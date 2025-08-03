package com.example.ApplicationA;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
//import com.example.ApplicationB.ControllerB;
@ComponentScan({"com.example.ApplicationB"})
@RestController
public class ControllerA {



    @GetMapping("/getA")
    public String getA()
    {

        return " Welcome From A";

    }
}
