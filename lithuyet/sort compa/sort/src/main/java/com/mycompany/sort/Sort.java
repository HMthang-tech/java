/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sort;

import java.util.Arrays;
import java.util.Comparator;

/**
 *
 * @author Admin
 */
public class Sort {
    public static void main(String[] args) {
        Integer[] n = { 12, 4, 44, 1,7,5};
         Arrays.sort(n,new Comparator<Integer>(){
            @Override
            public int compare(Integer o1, Integer o2) {
                // trả về 1 số âm or dương;
                // nếu o1 < o2 => o1 xuất hiện trước o2  return -1
                // nếu o1 > o2 => o 1 xuất hiện sau o2 return 1
                // sort sẽ sắp xếp từ 
             if(o1 < o2)
                return -1;
             else 
                 return 1;
            }
    });
         for( int x:n){
             System.out.print( x + " ");  
         }
}
}
