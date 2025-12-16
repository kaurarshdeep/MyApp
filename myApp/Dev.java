package com.example.myApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Dev {
    @Autowired //field injection method
    //private Laptop laptop; //instance variable by default is null so we will get exception
    @Qualifier("desktop")
    private Computer Comp;
   /* public Dev(Laptop laptop) //constructor
    {
        this.laptop = laptop;
    }*/
    public void build()
    {
        Comp.debug();
        System.out.println("Hi, Checking if it works.");

    }
}
