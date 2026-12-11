/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.asstractclass;

/**
 *
 * @author Admin
 */
public class meomeo extends DongVat{
     String gender;
    public meomeo(String name, String loai,String gender) {
        super(name, loai);
        this.gender = gender;
    }

    @Override
    public void sua() {
        System.out.println("méo méo méooooo");
    }

    @Override
    public void ngu() {
        System.out.println(" khò khò");
    }
    
}
