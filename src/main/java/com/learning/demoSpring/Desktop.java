package com.learning.demoSpring;


public class Desktop implements Computer {
    public Desktop(){
        System.out.println("Desktop Constructor");
    }
    public void compile(){
        System.out.println("Compiling using Desktop");
    }
}
