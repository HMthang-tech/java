package UDP;
import java.io.*;
import java.net.*;
import java.nio.*;

public class client_number {

	public static void main(String[] args) throws IOException {
		String s = "localhost";
		DatagramSocket datasocket = new DatagramSocket();
		int c = 10000;
		int d =200;
		ByteBuffer bytebuff = ByteBuffer.allocate(4);
		 bytebuff.putInt(c);
		 bytebuff.putInt(d);
		 
		 byte[] a = bytebuff.array();
		 
		 InetAddress ip = InetAddress.getByName(s);
		 
		 DatagramPacket datapack = new DatagramPacket(a, a.length,ip,12300);
		 
		 datasocket.send(datapack);
		 
		 

	}

}
