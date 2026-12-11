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
public class HocSinh {
    private String ma,name;
//    private Double toan , tiengviet,ngoaingu,vatli,hoa,sinh,su,dia,gdcd,cn; 
    private double [] diem;

//    public HocSinh(String name ,Double toan, Double tiengviet, Double ngoaingu, Double vatli, Double hoa, Double sinh,Double su, Double dia, Double gdcd, Double cn) {
//        this.name = name;
//        this.toan = toan;
//        this.tiengviet = tiengviet;
//        this.ngoaingu = ngoaingu;
//        this.vatli = vatli;
//        this.hoa = hoa;
//        this.sinh = sinh;
//        this.su = su;
//        this.dia = dia;
//        this.gdcd = gdcd;
//        this.cn = cn;
//    }
    public HocSinh(int ma,String name , double[] diem){
        this.ma = " HS" + String.format("%03d",ma);
        this.name = name;
        this.diem = new double[10];
      for(int i =0; i < 10; i++){
          this.diem[i] = diem[i];
      }
    }
//    public Double getDiemtb(){
//        return (this.toan + this.tiengviet + this.ngoaingu + this.vatli + this.hoa + this.sinh + this.su+ this.dia + this.gdcd + this.cn)/10;
//    }
    public double getDiemtb(){
        double tong = 0;
        for(int i =0; i< 10;i++){
            tong += this.diem[i];
        }
        return tong/10;
    }
    public String XepLoai(){
        String result = "";
        if(getDiemtb() >= 9 ) result ="Xuat SAC";
        else if(getDiemtb() >= 8 && getDiemtb() < 9) result = "Gioi";
        else if(getDiemtb() >= 7 && getDiemtb()< 8) result = "ngo ba kha";
        else if(getDiemtb() >= 5 && getDiemtb() < 7) result = " trung binh";
        else result = "NGUuuu";
        return result;
    }
    @Override
    public String toString() {
        return this.ma + " " + this.name + " "+" diemtb :" + getDiemtb() + " xep loai:" + XepLoai();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        ArrayList<HocSinh> haha = new ArrayList<>();
        for(int i = 0; i < n; i++){
            sc.nextLine();
            String name = sc.nextLine();
            double[] arr = new double [10]; 
             for(int j =0; j < 10;j++){
                 arr[j] = sc.nextDouble();
             }
             HocSinh hmthang = new HocSinh(i+1,name,arr);
             haha.add(hmthang);
        }
        Collections.sort(haha, new Comparator<HocSinh>(){
            @Override
            public int compare(HocSinh o1, HocSinh o2) {
              if(o1.getDiemtb() < o2.getDiemtb()) return 1;
               else return -1;
            }
        });
            for(HocSinh  x : haha){
        System.out.println(x);
    }
    }
    
}
