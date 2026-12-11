package soket;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;

public class client2 {

	public static void main(String[] args) throws UnknownHostException, IOException {
//	int port = 5000;
//	String host = "localhost";
//	Socket socket = new Socket(host, port);
//	//gửi
//	PrintWriter pw = new PrintWriter(socket.getOutputStream(), true);
//	pw.println("hello server ");
//	
//	//đọc
//	BufferedReader buffer = new BufferedReader(new InputStreamReader(socket.getInputStream()));
//	String tn = buffer.readLine();
//	
//	
//	
        platform a = new platform(1000,200);
        Thread t1 = new Thread(a);
        Thread t2 = new Thread(a);
         t1.start();
		 t2.start();
		 try {
			 t1.join();
			 t2.join();
			
		} catch (Exception e) {
			
		}
		 System.out.println("đa luồng kết thúc");
	}

}
