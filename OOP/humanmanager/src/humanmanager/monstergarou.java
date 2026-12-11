/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package humanmanager;

/**
 *
 * @author Admin
 */
public class monstergarou extends monster{
    public monstergarou(int hp, int mp, boolean alive) {
        super(hp, mp, alive);
    }
    public void attack() {
       
    }
    @Override
    public void mainsaitacu(){
        this.hp -= 500;
        this.mp = 500;
        if(this.hp <= 0){
            this.alive = false;
        }
        else this.alive = true;
    }
    @Override
    public String state(){
        String aliv ="";
        if(this.alive = true){
            aliv = " alive";
        }
        else aliv = "dead";
           return "thông tin thằng gà hp = " + this.hp + "\nmp = " + this.mp + "\nalive " + aliv;
        }
    
    }

