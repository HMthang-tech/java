package RMI;
import java.rmi.*;
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class server {
public static void main(String[] args ) {
	try {
		base tmp = new implebase(); 
//		Registry registry = LocateRegistry.createRegistry(1099);// tạo registry trên cổng 1099
		LocateRegistry.createRegistry(20000);
		System.out.println(" sever đá bắt đầu");
		Naming.rebind("rmi://localhost:20000/tong",tmp); // tmp : đổi tượng interface mà server đăng kí lên registry ,tong : teen  
//		System.out.println("đưa interface lên server ");
//		while(true) {
//		System.out.println("running");
//		Thread.sleep(5000);
//		}
	}
	catch(Exception e) {
		System.err.print(e);
	}
}
}
