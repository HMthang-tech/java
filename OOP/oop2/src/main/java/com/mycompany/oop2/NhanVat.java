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
public class NhanVat {
    private int power;
    private int hp;
    private boolean alive;

    public NhanVat(int power, int hp, boolean alive) {
        this.power = power;
        this.hp = hp;
        this.alive = alive;
    }

    @Override
    public String toString() {
        String tt ="";
        if(this.alive) tt = "alive";
        else tt= "dead";
        return "power=" + power + "\nhp=" + hp + "\nstate= " + tt;
    }
    public void namdoc(){
        if(this.alive){
        this.power -=2;
        this.hp -=15;
        if(this.hp <=0 || this.power <=0){
            this.power =0;
            this.hp =0;
            this.alive =false;
        }
        }
    }
    public void phuthuy(int power){
       if(this.alive){
        if(this.power <= power){
            this.hp =0;
            this.power =0;
            this.alive =false;
        }
        else{
            this.power  +=5;
        }
       }
    }
   public void dauthan(){
       if(this.alive){
            this.hp +=10;
            this.power +=2;
        }
   }
   public void soilder(int power){
       if(this.alive){
       if(this.power <= power){
           this.power =0;
            this.hp =0;
            this.alive =false;
       }
       else{ this.power += 7;
            this.hp +=5;
   }
       }
       
    }
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("nhap power cho nv:  ");
//        int power = sc.nextInt();
//        System.out.println("nhap hp cho nv:  ");
//        int hp =sc.nextInt();
//        int power = Integer.parseInt(sc.nextLine().substring(6));
//        int hp = Integer.parseInt(sc.nextLine().substring(6));
//        System.out.println("nhap trang thai");
//        sc.nextLine();
//        String temp= sc.nextLine();
//        boolean alive = false;
//        if(temp.equals("alive")) alive =true;
//        NhanVat thang =new NhanVat(power,hp,alive);
//        System.out.println("nhap so luong thu thach");
//        int challenge = sc.nextInt();
//        sc.nextLine();
//        for(int i =0; i < challenge; i++){
//            String t =sc.nextLine();//nhap challenge
//          if(t.equals("namdoc")){
//              thang.namdoc();
//          }
//          else if(t.equals("dauthan")){
//              thang.dauthan();
//          }
//          else if(t.charAt(0)=='s'){
//              int powerone = Integer.parseInt(t.substring(8));
//              thang.soilder(powerone);
//          }
//          else if(t.charAt(0) == 'p'){
//              int powertwo =Integer.parseInt(t.substring(8));
//              thang.phuthuy(powertwo);
//          }
//            System.out.println(thang);
//        }
  //  }
}
    

