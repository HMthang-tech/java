/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.asstractclass;

/**
 *
 * @author Admin
 */
public class SucVat extends DongVat{
   protected int age;
    public SucVat(String name, String loai,int age) {
        super(name, loai);
        this.age = age;
    }
    @Override
    public void sua(){
        System.out.println("meomeo");
    }
    @Override
    public void ngu(){
        
        System.out.println("gaugau");
    }
    @Override
    public String toString(){
        return super.toString() + " " + this.age;
        
    }
}
