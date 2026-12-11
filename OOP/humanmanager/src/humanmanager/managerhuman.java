/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package humanmanager;

import java.util.Date;

/**
 *
 * @author Admin
 */
public abstract class managerhuman {
 protected int hp;
 protected int mp;
 protected boolean alive;

  public managerhuman( int hp, int mp,boolean alive){
  this.hp = mp;
   this.mp = mp;
   this.alive = alive;
}
  public abstract void eat();
  public abstract void sleep();
  
      
  
}
