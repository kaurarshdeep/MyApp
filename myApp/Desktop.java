package com.example.myApp;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary

public class Desktop implements Computer {

    public void debug(){
        System.out.println("I am inside Desktop class ");
    }
}
