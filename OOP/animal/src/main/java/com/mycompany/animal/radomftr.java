/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.animal;

import java.util.Random;

/**
 *
 * @author Admin
 */
public class radomftr implements randomAnimal{

    @Override
    public Animal createAnimal() {
       Random vc = new Random();
     int c = vc.nextInt(0,3);
    if(c == 0) return new dog();
   if(c == 1) return new cat();
   if(c== 2) return new panda();
   return null;
    }
    
}
