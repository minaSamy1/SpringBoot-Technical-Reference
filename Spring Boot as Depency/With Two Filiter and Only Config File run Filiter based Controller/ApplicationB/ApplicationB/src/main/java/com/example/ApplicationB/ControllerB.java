package com.example.ApplicationB;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@Component
@RequestMapping(value = "/ControllerB")
public class ControllerB {

public void test()
{

    System.out.println(" welcome Test ");
}
@GetMapping("/getB")
    public static String getB()
    {

        return " Weclome From Application B ";

    }
}
