package UDP;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;
public class client {
   // convert int sang string
    public static void main(String[] args) throws IOException {
    	String host = "localhost";
         DatagramSocket socket = new DatagramSocket();
         int msg = 3;
         
 		byte[] data = String.valueOf(msg).getBytes(); //chuyển data thành byte
 		InetAddress address = InetAddress.getByName(host);//lấy địa chỉ cảu máy client
 		
 		
 		DatagramPacket packet = new DatagramPacket(data,data.length,address, 42398);
 		socket.send(packet);
 		
 		//nhận
 		// byte[] receiveData = new byte[1024];
 		
            DatagramPacket receivePacket = new DatagramPacket(data, data.length);
         socket.receive(receivePacket);
         String result = new String(receivePacket.getData(), 0,receivePacket.getLength()
         );
         int vcl = Integer.parseInt(result);
         System.out.println("data mà server trả về client " + vcl);
    }
}

