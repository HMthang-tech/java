package soket;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
/*nếu client có phương thức để đọc data mà server không có phương 
 * thức gửi thì sẽ lỗi từ client,ngược lại thì không sao
 */
public class server{
    public static void main(String[] args) throws IOException {
     int port = 2000;
    ServerSocket socketserver = new ServerSocket(port);
    Socket socket = socketserver.accept();
    System.out.println("đã connect");
    
    // luồng đọc data từ client
    BufferedReader buffer = new BufferedReader(
    		new InputStreamReader(socket.getInputStream()));
     String data = buffer.readLine();
     
      //gửi từ server sang client
      PrintWriter resend = new PrintWriter(socket.getOutputStream(),true);
      resend.println(" hello client  ");
    }
}