/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oop1;

/**
 *
 * @author Admin
 */
public class SinhVien {
     // private : pham vi truy cap 
    //thuoc tinh luon de o private
    private String name;
    private String age;
    private String birth;
    private Double gpa;
    //phuong thuc : de public, neu de o public thi co the truy cap duoc
   public void run(){ 
        System.out.println("run");
   }
        SinhVien(){
      // System.out.println("ham khoi tao(constructor)ko co tham so");
    }
       SinhVien(String ten, String tuoi, String namsinh, Double diem ){
         name = ten;
         age = tuoi;
         birth = namsinh;
         gpa = diem;
         // System.out.println("ham khoi tao(constructor)co tham so");
     }
       public void infor(){
           System.out.println(name + " " + age +" " + birth + " " + gpa);
       }
}
