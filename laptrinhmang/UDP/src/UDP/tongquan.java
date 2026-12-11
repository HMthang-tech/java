package UDP;

import java.io.*;
import java.net.*;
public class tongquan {
	public static String chanle(int[] n ) {
		int chan =0;
		int le =0;
		for (int x : n) {
			if (x % 2==0) chan++;
			else le++;
		}
		return "mang có số " + chan + " chẵn và  " + le + " số lẻ";
	
	}
	    public static void main(String[] args) throws Exception {
	        ServerSocket server = new ServerSocket(1234);

	        Socket socket = server.accept();

	        DataInputStream in = new DataInputStream(
	            socket.getInputStream()
	        );
	        int d =in.readInt();
	        
            int[] kq = new int [d];
           for (int i =0; i < d; i++){
        	   kq[i]= in.readInt();
		          }
           String s = chanle(kq);
           DataOutputStream out = new DataOutputStream(socket.getOutputStream());
	      out.writeUTF(s);

}
}