/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.baitapoop;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Baitapoop {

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
        Collections.sort(haha,new Comparator<HocSinh>() {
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

