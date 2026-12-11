
import java.util.ArrayList;
import java.util.Scanner;

public class  buoi1 {
	public static void main(String[] args) {
        // khai bao mang
      //  list<datatype> arr = new Arraylist<>();     : nguyeen thuy (int)
       // Array.list<datatype> arr = new Arraylist<>(); object (Integer)
       ArrayList<String> arr = new ArrayList<>();
       arr.add("sadad");
       arr.add("dấdwda");
       arr.add("adad");
       arr.add("dsadas");
       arr.add("đấ");
       for (String x : arr){
           System.out.println(x);
        }
}
}