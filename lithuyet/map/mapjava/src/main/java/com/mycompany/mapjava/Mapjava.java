/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mapjava;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;

/**
 *
 * @author Admin
 */
/* map : hash,liked,tree : dùng trong bài toán - tần suất xuất hiện
                                               - tìm kiếm; xóa; thêm.
*/
public class Mapjava {
    public static void main(String[] args){
        //Scanner sc = new Scanner(System.in);
        // hash map : tự động sắp xếp các phần tử từ nhỏ tới lớn xét theo key
              HashMap<Integer, Integer> ngay = new HashMap<>();
//            int n = sc.nextInt();
       // NHẬP 
       // Map.put(key,value); : key ko được trùng nhau;
         ngay.put(12,1);
         ngay.put(5,7);
         ngay.put(2,3);
         ngay.put(2,4);
         ngay.put(4,5); 
         ngay.put(7,5);
//         //mỗi phần tử trong map đều được goi là ENTRY vd: (1,2) (2,3)....
//             System.out.print(map.size());
             /* các map có thể có value giống nhau nhưng key bắt buộc phải khác nhau 
               để key trước không bị thay thế bởi key sau */
//             for(int i =0; i < n; i++){
//                 int tmp = sc.nextInt();
//                 map.put(tmp,1);
//             }
//             System.out.print(map);
                 // System.out.print(map.size());// đếm số lượng phần tử khác nhau
              // DUYỆT MAP
              //HÀM ENTRYSET: trả về tập chứa các giá trị trong map 
                Set<Map.Entry<Integer, Integer>> thangdz = ngay.entrySet();
                System.out.println("hashmap");
              for(Map.Entry<Integer, Integer> x : thangdz){
                  System.out.println(x); 
                  //OR
               //   System.out.println(thangngauvcl.getKey() + " " + thangngauvcl.getValue());
              }
              System.out.println(" ");
              //linkedmap : - các entry se có vị trí bất kì 
              LinkedHashMap<Integer,Integer> sike = new LinkedHashMap<>();
               sike.put(5,6);
               sike.put(1,2);
               sike.put(2,3);
               sike.put(4,5); 
               sike.put(2,1);
               Set<Map.Entry<Integer,Integer>> thangNgauvl = sike.entrySet();
               System.out.println("linkedhashmap");
               for(Map.Entry<Integer,Integer> ngaysike : thangNgauvl){
                   System.out.println(ngaysike); 
               }
                System.out.println(" ");
               // treemap : cos thứ tự 
               TreeMap<Integer,Integer> sikengay = new TreeMap<>();
               sikengay.put(5,6);
               sikengay.put(1,2);
               sikengay.put(2,3);
               sikengay.put(4,5); 
               sikengay.put(2,2);
               Set<Map.Entry<Integer,Integer>> siiike = sikengay.entrySet();
               System.out.println("tree map");
               for(Map.Entry<Integer,Integer> sikehaha : siiike){
                   System.out.println(sikehaha); 
               }
               System.out.println(" ");
               ArrayList<Map.Entry<Integer,Integer>> ar = new ArrayList<>();
               for(Map.Entry<Integer,Integer> haha :siiike){
                    ar.add(haha);
              }System.out.println("araylist");
              for(int i = 0; i < ar.size(); i++){
                  System.out.println(ar.get(i).getKey() + " = " + ar.get(i).getValue());
              }
               
    }                   
}
    


