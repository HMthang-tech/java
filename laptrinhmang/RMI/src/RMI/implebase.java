package RMI;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class implebase extends UnicastRemoteObject implements base{

	
	 public implebase() throws RemoteException{
		 super();
	 }
	@Override
	public int tong(int a, int b ) throws RemoteException {
		return a + b;
	}
	@Override
	public String shutdown() throws RemoteException {
		    new Thread(() -> {
		        try {
		            Thread.sleep(500);
		        } catch (Exception  e) {
		            Thread.currentThread().interrupt();
		        }

		        System.exit(0);
		    }).start();
		    return "server : shutdown thành công ";
		}
	}



