/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.payment;

/**
 *
 * @author Admin
 */
public class main {
    public static void main(String[] args) {
        chosepay Abstract = new momofactory();
        Payment itf = Abstract.pay();
        itf.pay(500000);
        chosepay visaabs = new visaFactory();
        Payment visa = visaabs.pay();
     //   visa.pay(1000000);
    }
}
