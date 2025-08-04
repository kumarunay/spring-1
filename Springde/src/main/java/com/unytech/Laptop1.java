package com.unytech;

import org.springframework.stereotype.Component;

@Component
public class Laptop1 implements Computer {

    public Laptop1(){
        System.out.println("Laptop object created");

    }
    @Override
    public void compile(){
        System.out.println("compiling from laptop ");
    }
}
