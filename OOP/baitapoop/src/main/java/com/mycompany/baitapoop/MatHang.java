/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baitapoop;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class MatHang {
    private String ma;
    private String name;
    private String donvi;
    private int giamua;
    private int giaban;

    public MatHang(int ma, String name, String donvi, int giamua, int giaban) {
        this.ma = "MH" + String.format("%03d",ma);
        this.name = name;
        this.donvi = donvi;
        this.giamua = giamua;
        this.giaban = giaban;
    }
    
    public MatHang(){
    }
    public int loiNhuan(){
       return this.giaban - this.giamua;
       }
    public String getMa(){
        return this.ma;
    }
    @Override
    public String toString() {
        return this.ma + " " + this.name + " " + this.donvi + " " + this.giamua + " " + this.giaban + " "+ this.loiNhuan();
    }
//     public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n =sc.nextInt();
//        ArrayList<MatHang> haha = new ArrayList<>();
//        for(int i = 0; i < n; i++){
//            sc.nextLine();
//        MatHang hmThang = new MatHang((i+1),sc.nextLine(),sc.nextLine(),sc.nextInt(),sc.nextInt());
//           haha.add(hmThang);
//         Collections.sort(haha,new Comparator<MatHang>(){
//            @Override
//            public int compare(MatHang o1, MatHang o2) {
//            if(o1.loiNhuan() != o2.loiNhuan()){
//                return (o2.loiNhuan() - o1.loiNhuan());
//            }
//            else return(o1.getMa().compareTo(o2.getMa()));
//            }
//        });
//            for(MatHang  x : haha){
//        System.out.println(x);
//    }
        
   // }
}

