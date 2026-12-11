/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.asstractclass;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Asstractclass {
    // 1 class muon chua method abstract thi bat buoc class do phai la abstract class
    // class abstract ko the tu khai bao 1 doi tuong ma ta co the dung no nhu 1 kieu data(1,2)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DongVat meo = new dog(sc.nextLine(),sc.nextLine());//1
        DongVat meoduc = new meomeo(sc.nextLine(),sc.nextLine(),sc.nextLine());
        meoduc.sua();
        meoduc.ngu();
        meo.ngu();
        meo.sua();
        DongVat dog = new SucVat(sc.nextLine(),sc.nextLine(), sc.nextInt());//2
        dog.ngu();
        dog.sua();
    }
}
