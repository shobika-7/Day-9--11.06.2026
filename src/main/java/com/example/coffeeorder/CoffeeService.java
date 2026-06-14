package com.example.coffeeorder;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CoffeeService {

    private List<coffeemodel> orders =
            new ArrayList<>();
    private int nextId=1;


    // Business logic: add coffee order
    public coffeemodel orderCoffee(
            coffeemodel coffee){

        orders.add(coffee);
        coffee.setId(nextId++);
        return coffee;
    }


    // Business logic: list all orders
    public List<coffeemodel> getOrders(){

        return orders;
    }
}