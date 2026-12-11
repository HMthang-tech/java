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
public class basicftr implements randomAnimal{
      int i = 0;
    @Override
    public Animal createAnimal(){
       if(i == 0){
           i++;
           System.out.println(i);
           return new dog();
       }
       if(i == 1){
           i++;
              System.out.println(i);
           return new cat();
       }
       if(i == 2){
           i = 0;
        System.out.println(i);
        return new panda();
       }
    return null;
    }

}
