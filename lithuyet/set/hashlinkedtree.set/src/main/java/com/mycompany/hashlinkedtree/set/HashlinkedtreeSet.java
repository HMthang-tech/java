/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hashlinkedtree.set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author Admin
 */
// SET : dùng cho các bài toán : search ; remove ; phần tử khác nhau trong mảng
public class HashlinkedtreeSet {
    public static void main(String[] args) {
      /* HASHSET : -  chỉ lưu được các phần tử khác nhau
                   - time tìm kiếm O(1)
                   - chỉ lưu phần tử kiểu object (aray.list)
                   - thư tự phần tử trong hashset có thứ tự bất kì*/
       //  Scanner thangngauvc = new Scanner (System.in);
        //KHAI BÁO 
       //Set<Integer> thangngauvl = new HashSet<>();
       HashSet<Integer> thangdz = new HashSet<>();
       thangdz.add(100);
       thangdz.add(350);
       thangdz.add(200);
        System.out.print("hashset : ");
        for(int x : thangdz){
        System.out.print(x +" ");
        }
        System.out.println();
        //HÀM SIZE : đếm số lượng phần tử trong mang;
//            System.out.print(thangdz.size());
        // HÀM CONTAINS : kiểm tra phần tử có trong set không
       // System.out.print(thangdz.contains());          
      //LINKED SET : giống hashset nhưng có thứ tự sắp xếp;
     LinkedHashSet<Integer> thanghaha = new LinkedHashSet<>(); //( thanghaha lúc này được gọi là 1 linnked)
        thanghaha.add(100);
        thanghaha.add(300);
        thanghaha.add(200);
        System.out.print(" linked set : ");
        for( int x : thanghaha){
            System.out.print( x + " " );
        }
        System.out.println(" ");
    /*TREE SET :- cài đặt cay đỏ đen, time search or xóa (logn)
                - lưu object
                - có thứ tự tăng dần
    */
        TreeSet<Integer> thangdapchai = new TreeSet<>();
//         int n = thangngauvc.nextInt();
//         for(int i = 0; i < n; i++){
//             int tmp = thangngauvc.nextInt();
//                thangdz.add(tmp);
//         }
          thangdapchai.add(100);
          thangdapchai.add(300);
          thangdapchai.add(200);
         System.out.print(" tree set : ");
         for(int x: thangdapchai){
             System.out.print(x +" ");
         }
        // tree link va hash co thu tu
    }
}



   