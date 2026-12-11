/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package connectedsql;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Vector;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Admin
 */
public class Connectedsql {

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:sqlserver://DESKTOP-3LJFDL2:1433;databaseName=javasql;encrypt=true;trustServerCertificate=true;";
        String user = "sa";
        String password = "123456";
        Connection connection = DriverManager.getConnection(url, user, password);
        //font chữ
        Font fs = new Font("Times New Roman", Font.BOLD, 20);
        Font fD = new Font("Arial", Font.BOLD, 14);
        //form GUI base
        JFrame jf = new JFrame("quan li thong tin pro cua anh thang pro max");
        jf.setSize(700, 700);
        jf.setDefaultCloseOperation(jf.EXIT_ON_CLOSE);
        jf.setLocationRelativeTo(null);
        jf.setVisible(true);
        jf.setLayout(null);
        //nhãn
        JLabel L = new JLabel("Anh Thắng Đập Chai");
        JLabel l1 = new JLabel("name");
        JLabel l2 = new JLabel("mssv");
        JLabel l3 = new JLabel("khoa");
        JLabel l4 = new JLabel("gpa");
        //text
        JTextField tf1 = new JTextField();
        JTextField tf2 = new JTextField();
        JTextField tf3 = new JTextField();
        JTextField tf4 = new JTextField();
        //Nút 
        JButton bt1 = new JButton("Exit");
        JButton bt2 = new JButton("Add");
        JButton bt3 = new JButton("update");
        JButton bt4 = new JButton("Search");
        JButton bt6 = new JButton("reload");
        //setBound
        bt1.setBounds(350, 210, 90, 30);
        bt2.setBounds(130, 250, 80, 30);
        bt3.setBounds(350, 250, 90, 30);
        bt4.setBounds(240, 250, 80, 30);
        bt6.setBounds(350, 170, 90, 30);
        tf1.setBounds(130, 80, 200, 30);
        tf2.setBounds(130, 120, 200, 30);
        tf3.setBounds(130, 160, 200, 30);
        tf4.setBounds(130, 200, 200, 30);
        l1.setBounds(70, 80, 50, 30);
        l2.setBounds(70, 120, 50, 30);
        l3.setBounds(70, 160, 50, 30);
        l4.setBounds(70, 200, 50, 30);
        L.setBounds(225, 30, 250, 30);
        //add
        jf.add(bt1);
        jf.add(bt2);
        jf.add(bt3);
        jf.add(bt4);
        jf.add(bt6);
        L.setFont(fs);
        jf.add(tf1);
        jf.add(tf2);
        jf.add(tf3);
        jf.add(tf4);
        jf.add(L);
        jf.add(l2);
        jf.add(l1);
        jf.add(l4);
        jf.add(l3);
        //connect
        try {
            //CONECT SQL
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            PreparedStatement aa = connection.createPreparedStatement();
            System.out.println("login successfull");
            // select data sql -> jframe
            String select = ("select* from student");
            ResultSet rs = aa.executeQuery(select);
            ResultSetMetaData rsdt = rs.getMetaData();
            int slcol = rsdt.getColumnCount();// lấy coloumn sql
            Vector<String> arrl1 = new Vector<>();//
            Vector<Vector<Object>> dtarrl = new Vector<>();// lấy ra data
            for (int i = 1; i <= slcol; i++) {
                String columname = rsdt.getColumnName(i);
                arrl1.add(columname);// add slcol vào Vector
            } // duyệt từng cột và lưu data vào 
            // một khi lặp hết 1 lượt rs.next sẽ xuống 1 row mới lại duyệt qua các column rồi add data
            while (rs.next()) {// duyệt hàng
                Vector<Object> cot = new Vector<>();
                for (int i = 1; i <= slcol; i++) {//duyệt column
                    // lấy sấp sĩ 2 số
                    if (i == 5) {
                        float colgpa = rs.getFloat(i);
                        String gpa2 = String.format("%.2f", colgpa);
                        cot.add(gpa2);
                    }
                    cot.add(rs.getObject(i));//add co
                };
                dtarrl.add(cot);
            }
            // gán data vào table
            DefaultTableModel tableModel = new DefaultTableModel(dtarrl, arrl1);// tạo kiểu table
            JTable tf5 = new JTable(tableModel);
            JScrollPane scrp = new JScrollPane(tf5);// trượt danh sách
            scrp.setBounds(20, 320, 650, 300);
            jf.add(scrp);

            //process event
            // add
            bt2.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    PreparedStatement pstmt;
                    // check mssv
                    String mssv = tf2.getText();
                    mssv = mssv.toUpperCase();
                    String mssvold;
                    int indexcol = 2;// cột của mssv
                    int rowCount = tableModel.getRowCount();
                    for (int i = 0; i < rowCount; i++) {
                        mssvold = (String) tableModel.getValueAt(i, indexcol);
                        if (mssv.equalsIgnoreCase(mssvold)) {
                            JOptionPane.showMessageDialog(jf, "thằng lon này có rồi hoặc msssv bị trùng thôi");
                            return;
                        }
                    }
                    try {
                        pstmt = connection.prepareStatement("Insert into student (HoTen, MSSV ,Khoa, GPA) values (?,?,?,?)");
                        if (tf1.getText().isEmpty() || tf2.getText().isEmpty() || tf3.getText().isEmpty() || tf4.getText().isEmpty()) {
                            JOptionPane.showMessageDialog(jf, "djt cu may nhập thông tin vào mới add được!");
                            return;
                        }
                        // chuẩn hóa name
                        String hoten = "";
                        String[] s = tf1.getText().split("\\s+");
                        for (String x : s) {
                            hoten += Character.toUpperCase(x.charAt(0));
                            for (int i = 1; i < x.length(); i++) {
                                hoten += Character.toLowerCase(x.charAt(i));
                            }
                            hoten += " ";
                        }
                        //chuẩn hóa mssv
//                     String[] k = tf2.getText().split("\\s+");
//                       for(String v : k){
//                           mssv += Character.toUpperCase(v.charAt(0));
//                           mssv += Character.toUpperCase(v.charAt(1));
//                           for(int j = 2; j < v.length(); j++){
//                       mssv += Character.toLowerCase(v.charAt(j));
//                           }
//                       }                      
                        String khoa = null;
                        khoa = tf3.getText().toUpperCase();
                        float gpa;
                        try {
                            gpa = Float.parseFloat(tf4.getText());
                            pstmt.setFloat(4, gpa);
                        } catch (Exception ex) {
                            JOptionPane.showMessageDialog(jf, "GPA là số cơ mà thằng đần");
                            return;
                        }
                        pstmt.setString(1, hoten);
                        pstmt.setString(2, mssv);
                        pstmt.setString(3, khoa);
                        pstmt.executeUpdate();
                        connection.commit();
                        //tạo row mới
                        Vector<Object> rownew = new Vector<>();
                        rownew.add(tableModel.getRowCount() + 1); // tăng STT 
                        rownew.add(hoten);
                        rownew.add(mssv);
                        rownew.add(khoa);
                        rownew.add(gpa);
                        tableModel.addRow(rownew);
                        tf1.setText("");
                        tf2.setText("");
                        tf3.setText("");
                        tf4.setText("");
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(jf, "đjt cụ mày đùa tao à, trung roi");
                    }
                }
            });
            //click mouse
            tf5.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    int row = tf5.getSelectedRow();
                    if (row >= 0) {
                        tf1.setText(tf5.getValueAt(row, 1).toString());
                        tf2.setText(tf5.getValueAt(row, 2).toString());
                        tf3.setText(tf5.getValueAt(row, 3).toString());
                        tf4.setText(tf5.getValueAt(row, 4).toString());
                    }
                }
            }); //update
            bt3.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    
                    String truyvan = "UPDATE student SET HoTen = ?, Mssv = ?, Khoa = ?, GPA = ? WHERE Mssv = ?;";
                     String truyvann = "select * from student";
                    try {
                    if (tf1.getText().isEmpty() || tf2.getText().isEmpty() || tf3.getText().isEmpty() || tf4.getText().isEmpty()) {
                         JOptionPane.showMessageDialog(jf, "vui long nhap day du thong tin truoc khi cap nhat");                        
                    }
                         String hoten = "";
                        String[] s = tf1.getText().split("\\s+");
                        for (String x : s) {
                            hoten += Character.toUpperCase(x.charAt(0));
                            for (int i = 1; i < x.length(); i++) {
                            hoten += Character.toLowerCase(x.charAt(i));
                            }
                            hoten += " ";
                        }
                    String Mssv = tf2.getText();
                    String khoa = tf3.getText();
                    float gpa = Float.parseFloat(tf4.getText());
                    PreparedStatement pstmt = connection.prepareStatement(truyvan);
                        pstmt.setString(1, hoten);
                        pstmt.setString(2, Mssv);
                        pstmt.setString(3, khoa);
                        pstmt.setFloat(4, gpa);
                        pstmt.setString(5,tf2.getText());
                        pstmt.executeUpdate();// so luong row duoc sua
                    
                        // load lại sau khi update
                        try {
                            tableModel.setRowCount(0);
                            String sql = "select * from student";
                            Statement stmt = connection.createStatement();
                            ResultSet rs = stmt.executeQuery(sql);
                            while (rs.next()) {
                                Vector<Object> row = new Vector<>();
                                row.add(rs.getInt("STT"));
                                row.add(rs.getString("HoTen"));
                                row.add(rs.getString("MSSV"));
                                row.add(rs.getString("Khoa"));
                                row.add(rs.getFloat("GPA"));
                                tableModel.addRow(row);
                            }
                            tf1.setText("");
                            tf2.setText("");
                            tf3.setText("");
                            tf4.setText("");
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    } catch (Exception b) {
                        System.out.println(b);
                    }
                }
            });
            // exit
            bt1.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    jf.setVisible(false);
                }
            });
            // search
            bt4.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    StringBuilder select = new StringBuilder("SELECT * FROM student WHERE 1=1");
                    ArrayList<Object> test = new ArrayList<>();
                    //kiểm tra data các ô luu vào test
                    if (!tf1.getText().trim().isEmpty()) {
                        select.append("AND HoTen LIKE ?");
                        test.add("%" + tf1.getText().trim() + "%");
                    }
                    if (!tf2.getText().trim().isEmpty()) {
                        select.append(" AND Mssv LIKE ?");
                        test.add("%" + tf2.getText().trim() + "%");
                    }
                    if (!tf3.getText().trim().isEmpty()) {
                        select.append("AND Khoa LIKE ?");
                        test.add("%" + tf3.getText().trim() + "%");
                    }
                    if (!tf4.getText().trim().isEmpty()) {
                        select.append("AND Gpa = ?");
                        try {
                            test.add(tf4.getText());
                        } catch (Exception fe) {
                            JOptionPane.showMessageDialog(jf, "GPA là số cơ mà thằng đần");
                            return;
                        }
                    }
                    if (test.isEmpty()) {
                        JOptionPane.showMessageDialog(jf, "đéo nhập cái gì thì tìm thế lon nào được !");
                        return;
                    }
                    try {
                        PreparedStatement stmt = connection.prepareStatement(select.toString());// thực hiện truy vấn
                        for (int i = 0; i < test.size(); i++) {
                            stmt.setObject(i + 1, test.get(i));
                        }
                        ResultSet rs = stmt.executeQuery();
                        //lưu data
                        DefaultTableModel tableModel = (DefaultTableModel) tf5.getModel();
                        tableModel.setRowCount(0);//xóa data cũ
                        while (rs.next()) {
                            Vector find = new Vector();
                            find.add(rs.getInt("STT"));
                            find.add(rs.getString("HoTen"));
                            find.add(rs.getString("Mssv"));
                            find.add(rs.getString("Khoa"));
                            find.add(rs.getFloat("GPA"));
                            tableModel.addRow(find);
                        }
                        tf1.setText("");
                        tf2.setText("");
                        tf3.setText("");
                        tf4.setText("");
                    } catch (Exception t) {
                        System.out.println(t);
                    }
                }
            });
            //reload
            bt6.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        tableModel.setRowCount(0);
                        String sql = "select * from student";
                        Statement stmt = connection.createStatement();
                        ResultSet rs = stmt.executeQuery(sql);
                        while (rs.next()) {
                            Vector<Object> row = new Vector<>();
                            row.add(rs.getInt("STT"));
                            row.add(rs.getString("HoTen"));
                            row.add(rs.getString("MSSV"));
                            row.add(rs.getString("Khoa"));
                            row.add(rs.getFloat("GPA"));
                            tableModel.addRow(row);
                        }
                        tf1.setText("");
                        tf2.setText("");
                        tf3.setText("");
                        tf4.setText("");
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            connection.rollback();
        }

    }
}
