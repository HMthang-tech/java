package tcp_string;

import java.io.*;
import java.net.*;
// gửi data cho server bằng số
public class client {

	public static void main(String[] args) throws IOException{
		int port = 2000;
		String host = "localhost";
        Socket socket = new Socket(host, port);
        
       //gửi data
       PrintWriter send = new PrintWriter(socket.getOutputStream(),true);
       send.println("hello server  ");
        
        //nhận data
        BufferedReader buff = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        String data = buff.readLine(); //doc data từ bufereader
        System.out.println("data từ server về " + data.toUpperCase());
        

}

	}


