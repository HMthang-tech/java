 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baitapoop;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class NhanVien {
    private String ma;
    private String name;
    private String chucvu;
    private int luongcoban;
    private int ngaycong;

    public NhanVien(int ma,String name, String chucvu, int luongcoban,int ngaycong) {
        this.ma = "NV" + String.format("%03d",ma);
        this.name = name;
        this.chucvu = chucvu;
        this.luongcoban = luongcoban;
        this.ngaycong = ngaycong;
    }
    public NhanVien(){
        
    }
    public int getLuong(){
        return this.ngaycong * this.luongcoban;
    }
    public int getThuong(){
        int luong = this.getLuong();
        if(this.ngaycong >= 25){
            return (int)(0.2 * luong);
        }
        else if(this.ngaycong >= 22 && this.ngaycong <= 25){
            return (int)(0.1 * luong);
        } 
            return 0;
    }
    public int phuCap(){
        switch (this.chucvu) {
            case "GD" -> {
                return 250000;
            }
            case "PGD" -> {
                return 200000;
            }
            case "TP" -> {
                return 180000;
            }
            default -> {
            }
        }
        return 150000;
    }
 public int tongLuong(){
     return this.getLuong() + this.phuCap();
 }
    @Override
    public String toString() {
        return  this.ma + " " + this.name + " " + this.chucvu + " " + this.getLuong() + " " + this.getThuong() + " " + this.phuCap() + " " + this.tongLuong();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
       ArrayList<NhanVien> arr = new ArrayList<>();
       for(int i =0; i < n; i++){
           sc.nextLine();
        NhanVien hmthang = new NhanVien(i+1,sc.nextLine(),sc.nextLine(),sc.nextInt(),sc.nextInt());
        arr.add(hmthang);
    }
       for(NhanVien x : arr){
           System.out.println(x);
       }
}
}
