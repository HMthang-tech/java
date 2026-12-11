/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.payment;

/**
 *
 * @author Admin
 */
public class momofactory extends chosepay{
    @Override
    Payment pay() {
        return new momopay();
    }
    
}
