/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package humanmanager;

/**
 *
 * @author Admin
 */
public abstract class monster extends managerhuman {
    public monster(int hp, int mp,boolean alive) {
        super(hp, mp, alive);
    }
    @Override
    public void eat() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    @Override
    public void sleep() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
public abstract void mainsaitacu();
public abstract String state();
    
}
