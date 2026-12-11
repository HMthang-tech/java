/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ocp_solid;

/**
 *
 * @author Admin
 */
public class OCP_SOLID {

    public static void main(String[] args) {
       _getCalculatorArea shape = new _getCalculatorArea();
       _areaCalculator hcn = new rectangle();
       _areaCalculator ht = new circle();
        System.out.println( shape._getarea(ht));
        System.out.println( shape._getarea(hcn));
        _areaCalculator hc = new hv();
        System.out.println(shape._getarea(hc));
    }
}
