package soket;

public class main {

	public static void  main(String[] args) {
        platform a = new platform(1000,100);
        Thread t1 = new Thread(a);
        Thread t2 = new Thread(a);
         t1.start();
		 t2.start();
		 try {
			 t1.join();
			 t2.join();
			
		} catch (Exception e) {
			
		}
		 System.out.println("đa luồng kết thúc");

	}
}
