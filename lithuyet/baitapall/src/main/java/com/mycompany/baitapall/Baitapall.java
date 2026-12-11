/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.baitapall;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Baitapall {
    public static void main(String[] args){
        Scanner thang123 = new Scanner(System.in);
/*        HashMap<String, String> ngay = new HashMap<>();
        ngay.put("thanghaha", "a");
        ngay.put("thangngauvcl", "aa");
        ngay.put("thabingay", "aaa");
        System.out.println("nhap username ");
        String username = thang123.nextLine();
        System.out.println("nhap pass word");
        String pass = thang123.nextLine();
        if (!ngay.containsKey(username)){
            System.out.println("NOT FIND USER");
        }
        else if (ngay.get(username).equals(pass)) {
            System.out.println("login success");
        }
        else{
            System.out.println("ACCOUNT INVITE");
        }
//        HashMap<Integer, Integer> anhthang = new HashMap<>();
//        anhthang.put(2, 4);
//        anhthang.put(4, 5);
//        int n = thang123.nextInt();
//        int[] t = new int[n];
//        for (int i = 0; i < n; i++) {
//            t[i] = thang123.nextInt();
//        }*/
    // sort cac cap toa do xy
    //Con diem trong he toa Oxy, sap xep cac diem nay theo hoanh do tang dan
//Neu 2 diem co cung hoanh do thi sap xep theo tung do tăng dần
       int n = thang123.nextInt();
      Integer[][] a = new Integer [n][2];
    for (int i = 0; i < n; i++){
          a[i][0]=thang123.nextInt();
          a[i][1]=thang123.nextInt();
    }
Arrays.sort(a, new Comparator<Integer[]>(){
              @Override
         public int compare(Integer[] o1, Integer[] o2){
                 if(o1[0] != o2[0]){
             return o1[0] - o2[0];
            }
               else{
                return o1[1]- o2[1];
                 }
            }
         });
                System.out.println("");
                 for (int i = 0; i < n; i++){
              System.out.println(a[i][0] + " " + a[i][1]);
    }
       
    }
}
