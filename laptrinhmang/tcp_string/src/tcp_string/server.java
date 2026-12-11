package tcp_string;
import java.net.*;
import java.io.*;

public class server {
   public static String congchuoi(String s ) {
	  return s+ " bye client";
   }
	public static void main(String[] args) throws IOException {
		int port = 2000;
		ServerSocket socketserver = new ServerSocket(port);
		System.out.println("đang chờ connect");
		Socket socket = socketserver.accept();
		System.out.println("connect thành công");
		//nhận
		BufferedReader buffer = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		String s = buffer.readLine();
		String d = congchuoi(s);
       //gửi
	   PrintWriter pw = new PrintWriter(socket.getOutputStream(), true);
	   pw.println(d);
	    
	}

}
