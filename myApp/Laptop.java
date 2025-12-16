package com.example.myApp;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component

public class Laptop implements Computer {

    public void debug(){
        System.out.println("I am inside laptop class");
    }
}
