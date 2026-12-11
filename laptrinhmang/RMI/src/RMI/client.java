package RMI;
import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class client {
    public static void main(String[] args ) throws RemoteException, NotBoundException, MalformedURLException {
	 
    	
    	   //connect tới rgistry ở địa chỉ và cổng 
//	         Registry registry = LocateRegistry.getRegistry("localhost", 1099);
    	// tạo obj tìm tên interface mà server đã đăng kí
  //  	 base haha = (base) registry.lookup("tong");
    	  //Naming
    	   LocateRegistry.getRegistry("localhost",20000);
	        base vch = (base)Naming.lookup("rmi://localhost:20000/tong");
	        System.out.println("client đã bắt đầu");
//	        Scanner sc = new Scanner(System.in);
//	        int cnt= sc.nextInt();
//	        while(true) {
//	        	System.out.println("nhập a ");
//                int a = sc.nextInt();
//                System.out.println("nhập b ");
//                int b = sc.nextInt();
//	            int result = haha.tong(a, b);
//	            System.out.println("Ket qua: " + result);
//	            cnt ++;
//            if(cnt == 1 || cnt !=1) {
//	        System.out.println("client :  gọi shutdown thành công");
//	        System.out.println();
//	         System.out.println(haha.shutdown());
//	              break; 
	            }
//	        }
//	        
	       
    }	    
}