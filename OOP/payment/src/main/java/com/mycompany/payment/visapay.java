/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.payment;

/**
 *
 * @author Admin
 */
public class visapay implements Payment{

    @Override
    public void pay(int t) {
        System.out.println("pay visa successful:" + t);
    }  
}
