/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ocp_solid;

/**
 *
 * @author Admin
 */
public class rectangle extends _areaCalculator {
   public float with = 5;
   public float height = 6;
    @Override
    public float _calculatorArea() {
        System.out.println("dien tich hinh cn");
        return with * height;
    }
    
}
