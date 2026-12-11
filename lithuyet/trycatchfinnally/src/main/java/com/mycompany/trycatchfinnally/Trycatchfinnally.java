/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.trycatchfinnally;

/**
 *
 * @author Admin
 */
public class Trycatchfinnally {

    public static void main(String[] args) {
        try { // chứa các đoạn code có thể gây lỗi cho hương trình và stop 
            
        }
        //n.commnit() : lưu lại data trên sql khi thực thi xong
        catch(Exception t){// tiếp tục thực thi các câu kệnh sau nếu try xảy ra lỗi
                           // nếu try ko error complier thì catch sẽ ko được thực thi
            //n.rollback() : khôi phục trạng thái ban đầu khi trong qáu trình nhập data bị eror
            
            
            
        }
        finally{// có thể có thêm finally vì nếu try có error hay ko thì finally vẫn sẽ được thực thi
            //có thể có nhiều catch 
            
        }
    }
}
