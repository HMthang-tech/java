/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ui;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 *
 * @author Admin
 */
public class base extends JFrame {

    private JLabel lb1, lb2, lb3, lb4, lb5;
    private JTextField jt1, jt2, jt3, jt4, jt5;
    private JButton bt1;

    public base(String title) {
        this.setTitle(title);
        lb1 = new JLabel("name");
        lb2 = new JLabel("birth");
        lb3 = new JLabel("classname");
        lb4 = new JLabel("gpa");
        lb5 = new JLabel("rank");

        this.add(lb1);
        this.add(lb2);
        this.add(lb3);
        this.add(lb4);
        this.add(lb5);

        jt1 = new JTextField("");
        jt2 = new JTextField("");
        jt3 = new JTextField("");
        jt4 = new JTextField("");
        jt5 = new JTextField("");

        this.add(jt1);
        this.add(jt2);
        this.add(jt3);
        this.add(jt4);
        this.add(jt5);

        this.setSize(500, 500);
        this.setDefaultCloseOperation(base.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setLocationRelativeTo(null);

        lb1.setBounds(50, 50, 50, 30);
        lb2.setBounds(50, 100, 50, 30);
        lb3.setBounds(50, 150, 80, 30);
        lb4.setBounds(50, 200, 50, 30);
        lb5.setBounds(50, 250, 50, 30);

        jt1.setBounds(120, 50, 200, 30);
        jt2.setBounds(120, 100, 200, 30);
        jt3.setBounds(120, 150, 200, 30);
        jt4.setBounds(120, 200, 200, 30);
        jt5.setBounds(120, 250, 200, 30);
        
    }

}
