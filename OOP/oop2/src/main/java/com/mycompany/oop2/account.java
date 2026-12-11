/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oop2;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class account {
    private String id,customerid,pin,soTaiKhoan;
    private int sodu;

    public account(String id, String customerid, String pin, String soTaiKhoan, int sodu) {
        this.id = id;
        this.customerid = customerid;
        this.pin = pin;
        this.soTaiKhoan = soTaiKhoan;
        this.sodu = sodu;
    }
    public void ntien(int tien){
        this.sodu += tien;
    }
    public void ck(int tien){
        if(this.sodu - 50000 >= tien){
            this.sodu -=tien;
        }
    }
    public static int findTk( account[] a, String sotaiKhoan){
        for(int i = 0; i < a.length;i++){
            if(a[i].soTaiKhoan.equals(sotaiKhoan)){
                return i;
            }
                }      
        return -1;
        }
    public int getsodu(){
        return this.sodu;
    }

    @Override
    public String toString() {
        return "id " +this.id + "\ncusid" + this.customerid + "\nnumber" + this.soTaiKhoan + "\nPIN" + this.pin + "\nbalance" + this.sodu + "------------";
    }
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        account[] accountlist = new account[n];
        for(int i =0; i < n; i++){
            sc.nextLine();
            accountlist[i] = new account(sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextInt());
        }
        int t = sc.nextInt();
        for(int i =0; i < t;i++){
            sc.nextLine();
            String chose = sc.nextLine();
            if(chose.equals("ntien")){
              String taikhoan =sc.next();
              int tien = sc.nextInt();
              int find = account.findTk(accountlist,taikhoan);
              accountlist[find].ntien(tien);
            }
            else if(chose.equals("ck")){
              String taikhoan =sc.nextLine();
              int tien = sc.nextInt();
              int find = account.findTk(accountlist,taikhoan);
              accountlist[find].ck(tien);
            }
            else {
                String x =sc.next();
                String y = sc.next();
                int tien = sc.nextInt();
                int find1 = account.findTk(accountlist,x);
                int find2 = account.findTk(accountlist, y);
                if(accountlist[find1].getsodu() - 50000 >= tien){
                    accountlist[find1].ck(tien);
                    accountlist[find2].ntien(tien);
                }
            }
            for(account x : accountlist){
                System.out.println(x);
            }
        }
         

    }
}
    
//Input :
//6
//85312
//sla8k
//690868516564
//08799297
//14800600
//s7dw2
//1d17c
//438356658671
//17847396
//2000000
//1r188
//ac8ak
//001206584176
//36339544
//37060060
//7clzi
//lak2l
//413371356595
//69857560
//66000006
//$2w88
//1cdkd
//652652106407
//67576215
//63000089
//11333
//12sb3
//227430161615
//76168654
//85068680
//6
//ntien 227430161615 95068608
//ck 652652166407 26060000
//tran 061286584176 652652106467 89000000
//ck 413371356595 67060800
//tran 413371356595 227430161615 12000000
//ck 001286584176 98868000
//ntien 227430161615 17080008
