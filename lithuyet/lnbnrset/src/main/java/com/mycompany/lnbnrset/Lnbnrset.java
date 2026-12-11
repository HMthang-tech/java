/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.lnbnrset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
/**
 *
 * @author Admin
 */
 public class Lnbnrset {
//       public static boolean linear(int[] a, int n, int x){
//           for(int i =0; i < n; i++){
//               if(a[i]== x) return true;
//           }
//           return false;
//       }
//       public static boolean linear(ArrayList <Integer> arr, int n, int x){
//           for(int i =0; i < n; i++){
//               if(arr.get(i)==x) return true;
//           } HÀM GET : lấy phần tử ra từ mảng;
//           return false;
//       }
       public static int linear(ArrayList <Integer> a, int n, int x){
           int tmp = 0;
           for(int i =0; i < n; i++){
               if(a.get(i)== x){
                   tmp = a.get(i);
                   System.out.println("FOUND");
                  return tmp;
           }
           }
            System.out.println("NOT FOUND");
           return 0;
       }
       public static int binary(ArrayList <Integer> a, int n, int x){
                int l = 0;
                int r = n-1;
                 while(l<= r){
                int mid = l+(r-l)/2;
                if(a.get(mid) == x){
                  return mid;
                }
                else if (a.get(mid) < x){
                    l = mid +1;
                }
                else{ r = mid -1;}
}
              return -1;
       }
        public static boolean binary(int[] a, int n, int x){
                int l =0;
                int r = n-1;
                 while(l<= r){
                int mid = l+(r-l)/2;
                if(a[mid] == x){
                  return true;
                }
                else if(a[mid] < x){
                    l = mid +1;
                }
                else{ r = mid -1;}
}
              return false;
       }
    public static void main(String[] args) {
        Scanner thangdz = new Scanner(System.in);
         //int n = thangdz.nextInt();
//         int x = thangdz.nextInt();
//             ArrayList<Integer> t = new ArrayList<>();
//             for(int i =0; i < n; i++){
//                  int tmp = thangdz.nextInt();
//                  t.add(tmp);
//              }
             int [] arr ={1,1,2,2,3,3,4,4,5,5};
             System.out.print(Arrays.binarySearch(arr,6));
    }
}
