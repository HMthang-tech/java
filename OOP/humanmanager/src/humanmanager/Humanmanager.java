/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package humanmanager;

import java.util.Date;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Humanmanager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhập chỉ số lần lượt cho garou hp mp ");
       int hpg = sc.nextInt();
       int mpg = sc.nextInt();
       boolean alive = true;
       monster commic = new monstergarou(hpg,mpg,alive);
         System.out.println("nhập chỉ số lần lượt cho anh hói hp mp ");
       int hps = sc.nextInt();
       int mps = sc.nextInt();
       boolean alivee = true;
         sc.nextLine();
       hero saitabuoi = new saitachim(hps,mps,alivee);
        System.out.println("nhập boss cho tk gà");
        String bossga = sc.nextLine();
       if(bossga.equals("saitacac")){
       commic.mainsaitacu();
           commic.state();
        }
        else System.out.println("kiểu deo j chả thua ");
        System.out.println("nhập boss cho anh hói");
        String bosssai = sc.nextLine();
        if(bosssai.equals("garoulon")){
            saitabuoi.garou();
            saitabuoi.state();
        }
    }
}
    
