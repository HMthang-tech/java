/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baitapall;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class bt2 {
    public static void main(String[] args) {
        Scanner thang = new Scanner(System.in);
        int n = thang.nextInt();
        int m = thang.nextInt();
        int[][] c = new int[n][m];
        int [][] t = new int [m][n];
        for (int i = 0; i <n; i++) {
            for (int j = 0; j < m; j++) {
                c[i][j] = thang.nextInt();
                   t[j][i] = c[i][j];
            }
        }
        //TÌM MIN MAX TRONG MA TRẬN VÀ IN RA VỊ TRÍ
        // TRONG JAVA : CHỈ SỐ CỦA MẢNG LUÔN BẮT ĐẦU TỪ 0 
       /* int min = c[0][0];
        int max = c[0][0];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <m; j++) {
                min = Math.min(min, c[i][j]);
                max = Math.max(max, c[i][j]);
            }
        }
        System.out.println("min" + min);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (c[i][j] == min) {
                    System.out.println(i + " " + j);
                }
            }
        } 
        System.out.println("max : " + max);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (c[i][j] == max) {
                    System.out.println(i + " " + j);
                }
            }
            System.out.println();
        }*/
       //SORT CÁC PHẦN TỬ MA TRẬN THEO HÀNG
      /* for(int i = 0; i < n;i++){
           Arrays.sort(c[i]);
       }
         for (int i = 0; i < n; i++) {
            for (int j = 0; j <m; j++) {
                System.out.print(c[i][j]+" ");
            }
             System.out.println(" ");
         }*/
      // SORT MA TRẬN THEO CỘT
      /* NOTE : PHẦN TỬ CỦA MẢNG HÀN VÀ CỘT NÊN GIỐNG NHAU ( N,N) OR (N,M)
       TRÁNH KHI GÁN MẢNG A CHO B MÀ CỠ MA TRẬN KO TƯƠNG THÍCH
      VD : int[][] c = new int[n][m];
          int [][] t = new int [n][m];
          for (int i = 0; i <n; i++) {
            for (int j = 0; j < m; j++) {
                c[i][j] = thang.nextInt();
                   t[j][i] = c[i][j];
      ==> sai, lúc này khi gán t[j][i] = c[i][j] ==> cỡ ma trận k tương thích 
      vì t lúc nay là MxN còn c là NxM => failed
      */
      /*for(int i =0;i< m;i++){
          Arrays.sort(t[i]);
      }
       for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(t[j][i]+ " ");
            }
             System.out.println(" ");
       }
*/
    }
}
