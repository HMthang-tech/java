/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.asstractclass;

/**
 *
 * @author Admin
 */
public abstract class DongVat {
    private String name;
    private String loai;
    
    public DongVat(String name, String loai) {
        this.name = name;
        this.loai = loai;
    }
    
   public abstract void sua();
   public abstract void ngu();
  
    public void keu(){
        System.out.println("meo meo");
    }
    public String toString(){
        return this.name + " " + this.loai;
    }
}
