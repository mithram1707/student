package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Student {
    @Autowired
    @Qualifier("Pen")

    writer w;
    // @Autowried
    // public student (Pen p){
    // this.p = p; }
    Pen p;
    @Autowired
    public void setP(Pen P){
        this.p = p;
    }
    public void study(){
        System.out.println("I am doing engineering");
    }
    public void writeexam(){
        p.write();

    }
    public Student(){
        System.out.println("student object has created");
    }
}
