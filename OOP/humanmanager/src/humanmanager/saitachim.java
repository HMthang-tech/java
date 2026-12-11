/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package humanmanager;

/**
 *
 * @author Admin
 */
public class saitachim extends hero{
    public saitachim(int hp, int mp, boolean alive) {
        super(hp, mp, alive);
    }      
//public void infor(){
//    this.hp = 1000;
//    this.mp = 500;
//    this.onepunch = 1000;
//    this.level = 1000;
//}
    
    public void attack() {
        int onepuch = 1000;
        int hp = 500;
        int mp = 500;
    }
    @Override
    public void garou(){
        this.hp -= 0;
        this.mp -= 0;
        if(this.hp <=0){
            this.alive = false;
        }
    }
    @Override
    public String state(){
        String aliv ="";
        if(this.alive = true){
            aliv = " alive";
        }
        else aliv = "dead";
           return " thông tin thằng hói : hp = " + this.hp + "\nmp = " + this.mp + "\nalive " + aliv;
        }
    
    }
    
