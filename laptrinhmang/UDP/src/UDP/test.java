package UDP;

public class test {

	public static void main(String[] args) {
		String msg = "anhthang";
		byte[] data = msg.getBytes();
		System.out.print("[");
		for (int i=0;i < data.length; i++){
			System.out.print(data[i]+",");
		}
		System.out.println("]");
	}

}
