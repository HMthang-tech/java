/*
  * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oop2;

/**
 *
 * @author Admin
 */
public class person {
    private String name, birth,gender;
  /*protected : khi khai bao cac attribute la portected thi chi co cac subclass cua class base moi co the truy cap vao cac attribute do duoc
    
    */
    public person(String name, String birth, String gender) {
        this.name = name;
        this.birth = birth;
        this.gender = gender;
    }

    @Override
    public String toString() {
        return this.name + " " + this.birth + " " + this.gender;
    }
    
}
