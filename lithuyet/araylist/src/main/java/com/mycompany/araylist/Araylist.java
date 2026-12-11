/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.araylist;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Araylist {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        // khai bao mang
      //  list<datatype> arr = new Arraylist<>();     : nguyeen thuy (int)
       // Array.list<datatype> arr = new Arraylist<>(); object (Integer)
       ArrayList<String> arr = new ArrayList<>();
       arr.add("sadad");
       arr.add("dấdwda");
       arr.add("adad");
       arr.add("dsadas");
       arr.add("đấ");
       for (String x : arr){
           System.out.println(x);
       }
        // arr.add(n) : them phan tu vao cuoi mang , them vao truoc duoc xep truoc
//        int n = sc.nextInt();
//        int x = sc.nextInt();
//        for(int i =0; i < n; i++){
//            int tmp = sc.nextInt();
//            arr.add(tmp);// nhap phan tu cho mang
        }
        //arr.remove(n) : xoa phan tu mang n : index 
        //arr.remove((object)n) ; xoa phan tu co gia tri n (ep n qua object)
//        arr.set(4, 2007);
//      for(int i =0; i < arr.size(); i++){
//          System.out.print(arr.get(i) + " " ); 
   // }   //arr.clear(); xoa toan bo o nho
      //  System.out.print(arr.isEmpty()); check list trong return true or false
       //System.out.print(arr.contains(x)); //kiem tra n co xuat hien trong mang khong return true or false
      // arr.set(x,n); ham thay doi value tu x ; index qua n :value
//    }        
}