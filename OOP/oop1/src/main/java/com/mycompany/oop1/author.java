/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oop1;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class author {
    private String hoTen,chucVu,ma;
    private int luongCoBan,ngayCong;

    public author(String ma, String hoTen, String chucVu, int luongCoBan, int ngayCong) {
        this.ma = ma;
        this.hoTen = hoTen;
        this.chucVu = chucVu;
        this.luongCoBan = luongCoBan;
        this.ngayCong = ngayCong;
    }
    public int getLuong(){
        return this.luongCoBan*this.ngayCong;
    }
    public int thuong(){
        int luong = this.luongCoBan;
        if(this.ngayCong > 25){
            return (int)(0.2 * luong);
        }
        else if(this.ngayCong >= 22 && this.ngayCong <= 25){
            return (int)(0.1*luong);
        }
        return 0;
    }
    public int chucVu(){
        if(this.chucVu.equals("GD")) return 250000;
        else if(this.chucVu.equals("PGD")) return 200000;
        else if(this.chucVu.equals("TP")) return 180000;
       return 150000;
    }

    @Override
    public String toString() {
        return this.ma + " " + this.hoTen + " " + this.chucVu + " " + this.getLuong() + " " + this.ngayCong + " " + this.chucVu();
    }
    
    
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       author x = new author("NV0" + sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextInt(), sc.nextInt());
         System.out.println(x);
    }
}
