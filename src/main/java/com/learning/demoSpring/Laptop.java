package com.learning.demoSpring;



public class Laptop implements Computer{
    public Laptop(){
        System.out.println("Laptop Constructor");
    }
    public void compile(){
        System.out.println("Compiling using Laptop");
    }
}
