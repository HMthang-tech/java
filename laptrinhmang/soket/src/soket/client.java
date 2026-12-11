package soket;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Scanner;


public class client {
    public static void main(String[] args) throws UnknownHostException, IOException {
     	String host = "localhost";
    	int port = 2000;
        Socket socket = new Socket(host, port);
      
       //gửi data
       PrintWriter send = new PrintWriter(socket.getOutputStream(),true);
       send.println("hello server ");
        
        //nhận data
        BufferedReader buff = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        String data = buff.readLine(); //doc data từ bufereader
        System.out.println("data từ server về " + data.toUpperCase());
        
//        platform a = new platform(1000,100);
//        Thread t1 = new Thread(a);
//        Thread t2 = new Thread(a);
//         t1.start();
//		 t2.start();
//		 try {
//			 t1.join();
//			 t2.join();
//			
//		} catch (Exception e) {
//			
//		}
    	        Socket socket = new Socket("localhost", 1234);

    	        DataOutputStream out = new DataOutputStream(
    	            socket.getOutputStream()
    	        );
    	        int[] a = {10, 21, 33, 40, 50};
    	        out.writeInt(a.length);
    	        for (int i=0;i <a.length;i++) {
    	            out.writeInt(a[i]);
    	        }
    	        out.flush();
    	        
           DataInputStream in = new DataInputStream(socket.getInputStream());
           String s =in.readUTF();
           System.out.println("data mà server trả về là "+ s);
    
    }
    
	}

