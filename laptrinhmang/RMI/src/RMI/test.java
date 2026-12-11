package RMI;

import java.util.Scanner;

public class test {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("nhập a ");
        int b = sc.nextInt();
        if(!Character.isDigit(b)) System.out.println("là số");
        else System.out.println("là char");

	}

}
