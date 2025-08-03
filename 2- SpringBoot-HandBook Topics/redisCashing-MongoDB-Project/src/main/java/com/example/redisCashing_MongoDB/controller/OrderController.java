package com.example.redisCashing_MongoDB.controller;


import com.example.redisCashing_MongoDB.Entity.Orders;
import com.example.redisCashing_MongoDB.services.OrderServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("orderApi")

public class OrderController {


    @Autowired
    private OrderServices services;

    @PostMapping("/adding")
    public ResponseEntity<Orders> createOrder(@RequestBody Orders order) {

        Orders o = services.createOrder(order);

        return ResponseEntity.ok(o);

    }


    @GetMapping("/order/{orderid}")
    public ResponseEntity<Orders> getOrder(@PathVariable int orderid) {


        Orders o = services.getOrders(orderid);

        return ResponseEntity.status(HttpStatus.OK).body(o);
    }

    @DeleteMapping("/order/{orderid}")
    public ResponseEntity<String> deleteOrder(@PathVariable int orderid) {


        boolean o = services.deleteOrders(orderid);
        if (o) {
            return ResponseEntity.status(HttpStatus.OK).body(" Ordere Deleted Successfully");
        }
        return ResponseEntity.status(HttpStatus.OK).body("Ordere  Faild Deleted Successfully");
    }


    @PutMapping("/order/{orderid}")
    public ResponseEntity<String> updateOrder(@PathVariable int orderid, String name) {


        Orders o= services. updateOrder(orderid, name);
        if (o !=null) {
            return ResponseEntity.status(HttpStatus.OK).body(" Ordere Updated Successfully");
        }
        return ResponseEntity.status(HttpStatus.OK).body("Ordere  Faild Updated ");
    }

    @GetMapping("/orders")
    public ResponseEntity<List<Orders>> getOrders() {


        List<Orders> o = services.getOrders();

        return ResponseEntity.status(HttpStatus.OK).body(o);
    }
}
