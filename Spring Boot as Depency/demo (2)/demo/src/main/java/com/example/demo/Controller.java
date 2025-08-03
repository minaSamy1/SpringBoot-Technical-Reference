package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.ApplicationB.ControllerB;
@ComponentScan({"com.example.ApplicationB"})
@RestController
public class Controller {


 @Autowired
   private ControllerB cc;

    @GetMapping("/get")
    public String GetApi()
    {
        cc.test();
       System.out.println( ControllerB.getB())
        return " Wecolme from Application A";

    }
}
