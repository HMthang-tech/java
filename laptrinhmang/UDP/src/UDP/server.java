package UDP;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.Inet4Address;
import java.net.InetAddress;

public class server {
	   // convert int sang string
	public static int chanle(int n ) {
		 
		if( n % 2 ==0) return 0 ;
		else return 1;
	}
	public static void main(String[] args) throws IOException {
	      int PORT = 42398;
	      DatagramSocket socket = new DatagramSocket(PORT);// lắng nghe trên cổng
	      System.out.println(" đang lắn nghe ở " + PORT);
	      byte[] byt = new byte[1024];// tạo mạng byte chứa dữ liệu
	      DatagramPacket packag = new DatagramPacket(byt,byt.length);// tạo data gram nó dùng mảng byte để chứa dữ liệu
	      socket.receive(packag);// socket sẽ nhận data vào datagram
	      String message = new String(packag.getData(),0,packag.getLength());// tham số STRING(byte[] tức là lúc này datagram chính là mảng byte, đõ từ index 0, độ dài của gói tin)
	      int change = Integer.parseInt(message);
	       int kq = chanle(change);
	      //đọc ip và port từ packet cũ
	      InetAddress ip = packag.getAddress();
	      int port = packag.getPort();
	      //đòng gói và gửi
	      // có thể dùng mảng byte cũ thay vì tạo mảng mới tối ưu
	   //   byte[] bytgui =String.valueOf(kq).getBytes(); 
	      byt = String.valueOf(kq).getBytes();
	      DatagramPacket guipack = new DatagramPacket(byt, byt.length,ip,port);
	      
	      socket.send(guipack);
	      
          socket.close();
	}

}
