package soket;

public class platform implements Runnable {

	public int money;
	public int neymon;
	public platform(int money, int neymon) {
		this.money  = money;
		this.neymon = neymon;
	}
	@Override
	public synchronized void run() { // synchronized : khi luồng nào truy cập trước thì hàm sẽ thuộc về luồng đó 
		
		while (money > 0 ){
			try {
				Thread.sleep(1000);
			   money -=neymon;
			   System.out.println("số tiền còn lại là " + money);
			 if(money ==0 ) {
				 System.out.println("hêt tiền dồi");
			 }
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
		}
		
	}
	
}
