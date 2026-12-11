/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.javalon;

import java.io.File;
import java.io.IOException;

/**
 *
 * @author Admin
 */
public class Javalon {

    public static void main(String[] args) throws IOException {
      File selectedFile = new File("C:/Users/Admin/Pictures/photo/meme-meo-haha-01.webp"); 

if (selectedFile.exists()) {
    // Lấy đường dẫn tuyệt đối
    String absolutePath = selectedFile.getAbsolutePath(); 
    // Lấy đường dẫn chuẩn (đã giải quyết mọi ký hiệu như "../")
    String canonicalPath = selectedFile.getCanonicalPath(); 
    
    System.out.println("Đường dẫn Tuyệt đối: " + absolutePath);
    System.out.println("Đường dẫn Chuẩn: " + canonicalPath);
    
    // Tạo ImageIcon từ đường dẫn tuyệt đối
    // ImageIcon icon = new ImageIcon(absolutePath);
} else {
    System.err.println("Tệp không tồn tại.");
}
    }
}
