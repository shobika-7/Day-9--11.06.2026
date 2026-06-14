package com.example.coffeeorder;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffee")

public class CoffeeController {

    private final CoffeeService service;

    public CoffeeController(
            CoffeeService service){

        this.service = service;
    }


    @PostMapping
    public coffeemodel orderCoffee(
            @RequestBody coffeemodel coffee){

        return service.orderCoffee(coffee);
    }


    @GetMapping
    public List<coffeemodel> getOrders(){

        return service.getOrders();
    }
}