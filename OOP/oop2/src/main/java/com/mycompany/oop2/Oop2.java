/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.oop2;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Oop2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhap power cho nv:  ");
        int power = sc.nextInt();
        System.out.println("nhap hp cho nv:  ");
        int hp =sc.nextInt();
//        int power = Integer.parseInt(sc.nextLine().substring(6));
//        int hp = Integer.parseInt(sc.nextLine().substring(6));
        System.out.println("nhap trang thai");
        sc.nextLine();
        String temp= sc.nextLine();
        boolean alive = false;
        if(temp.equals("alive")) alive =true;
        NhanVat thangdz =new NhanVat(power,hp,alive);
        System.out.println("nhap so luong thu thach");
        int challenge = sc.nextInt();
   
        for(int i =0; i < challenge; i++){
            String t =sc.nextLine();//nhap challenge
          if(t.equals("namdoc")){
              thangdz.namdoc();      
          }
          else if(t.equals("dauthan")){
              thangdz.dauthan();
          }
          else if(t.charAt(0)=='s'){
              int powerone = Integer.parseInt(t.substring(9));
              thangdz.soilder(powerone);
          }
          else if(t.charAt(0) == 'p'){
              int powertwo =Integer.parseInt(t.substring(9));
              thangdz.phuthuy(powertwo);
          }
            System.out.println(thangdz);
        }
    }
}
