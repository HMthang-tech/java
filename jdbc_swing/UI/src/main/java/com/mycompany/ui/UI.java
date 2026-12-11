/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 *
 * @author Admin
 */
public class UI {

    public static void main(String[] args) {
    	base haha = new base("hehe");
//       JFrame jf = new JFrame();
       haha.setSize(400,400);
       haha.setDefaultCloseOperation(haha.EXIT_ON_CLOSE);
      haha.setLocationRelativeTo(null);
       haha.setVisible(true);
       haha.setLayout(null);
//       JLabel l1 = new JLabel("firts number");
//       JLabel l2 = new JLabel("second number");
//       JLabel l3 = new JLabel("result");
//        
//       JTextField tf1 = new JTextField();
//       JTextField tf2 = new JTextField();
//       JTextField tf3 = new JTextField();
//        
//       JButton bt1 = new JButton("cộng");
//        JButton bt2 = new JButton("nhân");
//         JButton bt3 = new JButton("xóa");
//          JButton bt4 = new JButton("trừ");
//           JButton bt5 = new JButton("chia");
//         
//      l1.setBounds(20,50,80,30);
//      l2.setBounds(20,110,80,30);
//      l3.setBounds(20,170,80,30);
//        
//      tf1.setBounds(130,50,110,30);
//      tf2.setBounds(130,110,110,30);
//      tf3.setBounds(130,170,110,30);
//           
//      bt3.setBounds(20,230,70,20);
//      bt1.setBounds(20,260,70,20);
//      bt4.setBounds(100,260,70,20);
//      bt2.setBounds(180,260,70,20);
//      bt5.setBounds(260,260,70,20);
//      bt3.addActionListener(new ActionListener(){
//           @Override
//           public void actionPerformed(ActionEvent e) {
//            tf1.setText("");
//            tf2.setText("");
//            tf3.setText("");
//           }
//          
//      });
//      bt1.addActionListener(new ActionListener(){
//           @Override
//           public void actionPerformed(ActionEvent e) {
//            int so1 = Integer.parseInt(tf1.getText());
//            int so2 = Integer.parseInt(tf2.getText());
//             tf3.setText(so1 + so2 + " ");
//           }
//      });
//      bt4.addActionListener(new ActionListener(){
//           @Override
//           public void actionPerformed(ActionEvent e) {
//          int so1 = Integer.parseInt(tf1.getText());
//            int so2 = Integer.parseInt(tf2.getText());
//            if(so1 < so2){
//             JOptionPane.showMessageDialog(jf,"trừ thế lon nào được hả thằng ngu NHẬP LẠI");   
//            }  
//            else{ tf3.setText(so1 - so2 + " ");
//            }
//           }
//      });
//      bt2.addActionListener(new ActionListener(){
//           @Override
//           public void actionPerformed(ActionEvent e) {
//            int so1 = Integer.parseInt(tf1.getText());
//            int so2 = Integer.parseInt(tf2.getText());
//             tf3.setText(so1 * so2 + " ");
//           }
//      });
//      bt5.addActionListener(new ActionListener(){
//           @Override
//           public void actionPerformed(ActionEvent e) {
//           int so1 = Integer.parseInt(tf1.getText());
//            int so2 = Integer.parseInt(tf2.getText());
//            if(so1 <=0  || so2 <=0){
//                 JOptionPane.showMessageDialog(jf,"mày bị nguu à nhập số to lên");
//            }
//            
//            else {tf3.setText(so1 / so2 + " ");
//            }
//           }
//      });
//    jf.add(l1); jf.add(l2); jf.add(l3); 
//    jf.add(tf1); jf.add(tf2); jf.add(tf3);
//    jf.add(bt1); jf.add(bt2); jf.add(bt3); jf.add(bt4); jf.add(bt5);
}
}

