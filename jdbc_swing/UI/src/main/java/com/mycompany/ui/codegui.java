/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 *
 * @author Admin
 */
public class codegui {
    public static void main(String[] args) {
        JFrame  jf = new JFrame("nhập account");
        jf.setSize(600,600);//do rong cua khung
        jf.setDefaultCloseOperation(jf.EXIT_ON_CLOSE);//close tab
        jf.setLocationRelativeTo(null);//hien thi khung ra giua man hinh
        jf.setVisible(true);//hien thi frame
        jf.setLayout(null);// khung
        JButton jg = new JButton("login");
        JLabel jt = new JLabel("username : ");
        jt.setBounds(200,200,90,30);
        jf.add(jt);
        JLabel jt1 = new JLabel("password : ");
        jt1.setBounds(200,250,90,30);
        jf.add(jt1);
        //textfeild
        JTextField jt2 = new JTextField("");
      //    jt2.setBackground(Color.blue);
        jt2.setBounds(310,200,90,30);
        jf.add(jt2);
//        JTextField jt3 = new JTextField("");
        JPasswordField jt3 = new JPasswordField();
      //  jt3.setBackground(Color.yellow);
        jt3.setBounds(310,250,90,30);
        jf.add(jt3);
        
        jg.addActionListener(new ActionListener(){// process van de khi click vao frame jg
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println(jt2.getText());
                System.out.println(jt3.getPassword());
        }
        });
             jg.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                if(jt2.getText().equals("anhthangdz") && String.valueOf(jt3.getPassword()).equals("123456xyz")){
                    JOptionPane.showMessageDialog(jf,"đúng rồi +_+ ấn ok đi còn nhìn cái đéo gì");
                }
                 else if(jt2.getText().equals("") && String.valueOf(jt3.getPassword()).equals("") ){
                    JOptionPane.showMessageDialog(jf," mày đã nhập cái gì đâu đâu mà đòi login hả BỊ NGU À !");
                 }
                else if(jt2.getText().equals("")){
                     JOptionPane.showMessageDialog(jf,"mày đã nhập tài khoản đâu mà login hả thằng ngu");
                }
                else if(String.valueOf(jt3.getPassword()).equals("") ){
                    JOptionPane.showMessageDialog(jf,"đã nhập password đâu thằng nguu");
                }
                else {
                     JOptionPane.showMessageDialog(jf," Sai rồi! cái ac cũng đéo nhớ sống làm đéo gì cho chật đất");
                }
            }
    });
        
             //        jg.setBounds(x,y,width,height)
        jg.setBounds(250,350,80,20);
        jf.add(jg);// them nut vao frame jf
    }
}
