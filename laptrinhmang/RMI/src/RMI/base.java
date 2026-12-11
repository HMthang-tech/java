package RMI;

import java.rmi.Remote;
import java.rmi.RemoteException;


public interface base extends Remote {
     public int tong(int a ,int b) throws RemoteException;
     public String shutdown() throws RemoteException;
}
