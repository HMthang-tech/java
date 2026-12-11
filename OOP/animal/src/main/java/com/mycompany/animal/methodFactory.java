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
public class methodFactory {
    public static void main(String[] args) {
         randomAnimal random = null;
         Random sc= new Random();
        int i = sc.nextInt(0,2);
         if(i == 0) 
         {random = new radomftr();
             System.out.println("radom");
         }
         else if(i == 1) {
             random = new basicftr();
             System.out.println("basic");
        }
         System.out.println(random.createAnimal().sua());
         System.out.println(random.createAnimal().state());
         System.out.println(random.createAnimal().sua());
         System.out.println(random.createAnimal().state());
         System.out.println(random.createAnimal().sua());
         System.out.println(random.createAnimal().state());
         
}
}
