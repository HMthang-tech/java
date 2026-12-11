/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.asstractclass;

/**
 *
 * @author Admin
 */
public class dog extends DongVat {
    public dog(String name, String loai) {
        super(name, loai);
    }
    
    @Override
    public void sua(){
        System.out.println("meo meo");
    }
    @Override
        public void ngu(){
            System.out.println("zzzzz");
        }
    @Override
      public String toString(){
          return super.toString();
    }
}
    

