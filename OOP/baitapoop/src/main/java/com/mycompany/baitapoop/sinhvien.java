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
public class sinhvien{
  //  Scanner st = new Scanner (System.in);
    /* các thuộc tính không có key static khi gán cho nhiều object 
    thì mỗi thuộc tính của các object đều riêng biệt và 
    ko liên quan gì dến nhau gọi là OBJECT ATTRIBUTE.
    */
      private String id;
      private String name;
      private String birth;
      private String classname;
      private Double gpa;
       /* CON TRO this : - phan biet tham so(ham constructor) va thuoc tinh(class sinhvien)
  */
      /* key static : chỉ ra thuộc tính thuộc về class 
      dùng chung cho tất cả các đối tượng trong class đó gọi là CLASS ATTRIBUTE
      */
      public static int Count = 0;// dem so luong object  cua class duoc khai bao
// ko tham so
    public sinhvien() {

    }
      // co tham so
//    public sinhvien(String name, String birth, String id, String classname, Float gpa){
//        this.Count++;
//        this.name = name;
//        this.birth = birth;
//        this.id = id;
//        this.classname = classname;
//        this.gpa = gpa;
    
 public sinhvien(String id,String name, String birth, String classname, Double gpa){
        this.id = id; // in ra 3 so 0 truoc id
        this.name = name;
        this.birth = birth;
        this.classname = classname;
        this.gpa = gpa;
 }
//     sinhvien(String ten, String ngaysinh, String mssv,String tenlop,Float diem){
//         name = ten;
//         birth = ngaysinh;
//         classname = tenlop;
//         gpa = diem;
//     }
//     public void infor(){
//         System.out.println(this.id + " " + this.name + " " + this.birth + " " + this.classname + " "+ this.gpa);
//     }
//     public static void main(String[] args) {
//        Scanner sc = new Scanner (System.in);
//        // 2 cach co the nhap tu ham constructor
////     sinhvien x = new sinhvien("hoangminhthang", " 04/04/2005", 2,3,4);
//        sinhvien x = new sinhvien(sc.nextLine(), sc.nextLine(), sc.nextDouble(),sc.nextDouble(), sc.nextDouble());
//        x.infor();
//    }
     //DD/MM/YYY : check o vi tri 1 va 3 if indx 1 va 3  = / => d/m/yyyy insert them so 0 vao truoc 1 va 3
     public void chuanhoans(){
          StringBuilder sc = new StringBuilder(birth);
         if(sc.charAt(1) == '/'){
             sc.insert(0, '0');
         }
             if(sc.charAt(4)== '/'){
                 sc.insert(3,'0');
         }
             birth = sc.toString();   // chuyen birth tu stringbuilder ve chuoi string
     }
     public void ChuanHoaTen(){
         String[] t = this.name.split("\\s+");
         String a ="";
         for(String x : t ){
             Character.toUpperCase(x.charAt(0));// + chu cai dau tien vao chuoi a
             for(int j = 1; j < x.length();j++){
                 Character.toLowerCase(x.charAt(j));
             }
         }
     }
     /* GETTER : lay ra 1 thuoc tinh or phuong thuc cua 1 object
    */
        public String GetName(){
            return this.name;
        }
        public double GetGpa(){
            return this.gpa;
        }
        // SETTER : thay doi gia tri cua 1 attribute or method cua object 
        public void SetGpa(double gpa){
            this.gpa = gpa;
        }
      
    @Override
    public String toString(){
        return "sinhvien" + "id=" + this.id + ", name=" + this.name + ", birth=" + this.birth + ", classname=" + this.classname + ", gpa=" + String.format("%.2f",gpa);
    }
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//      int n = sc.nextInt();
//    ArrayList<sinhvien> anhthang = new ArrayList<>();
//        for(int i = 1; i <= n; i++){
//           sc.nextLine();
//          sinhvien thangdz = new sinhvien(i,sc.nextLine(), sc.nextLine(),sc.nextLine(),sc.nextDouble());
//          thangdz.ChuanHoaTen();
//          thangdz.chuanhoans();
//          anhthang.add(thangdz);
//    }
//        
    }

    

    

