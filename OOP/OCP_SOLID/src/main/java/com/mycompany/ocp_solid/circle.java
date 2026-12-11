/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ocp_solid;

import static java.lang.Math.PI;

/**
 *
 * @author Admin
 */
public class circle extends _areaCalculator{
       public float r = 10;
      public final float PI = (float) 3.14;
     @Override
    public float _calculatorArea() {
        System.out.println("chu vi hinh tron");
        return r * r * PI;
    }
}
