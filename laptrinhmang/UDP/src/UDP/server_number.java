package UDP;
import java.io.*;
import java.net.*;
import java.nio.*;
import java.util.concurrent.StructuredTaskScope;
public class server_number {

	public static void main(String[] args) throws IOException{
		int port = 12300;
		  DatagramSocket socket = new DatagramSocket(port);
		  byte[] bytee = new byte[1024];
		  DatagramPacket datapack = new DatagramPacket(bytee, bytee.length);
		  socket.receive(datapack);
		  ByteBuffer buffer = ByteBuffer.wrap(
				    datapack.getData(), 0, datapack.getLength()
				);
		  int a = buffer.getInt();
		  System.out.println("data của client " + a);

	}

}
