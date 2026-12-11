/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oop2;

/**
 *
 * @author Admin
 */
public class students extends person {
    private String claasname;
    private Double gpa;

    public students(String claasname, Double gpa, String name, String birth, String gender) {
        super(name, birth, gender);
        this.claasname = claasname;
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return super.toString()+ " "+ this.claasname + " " + this.gpa;
    }
   

   
    }
    

