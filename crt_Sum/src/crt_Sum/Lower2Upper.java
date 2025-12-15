package crt_Sum;
import java.util.*;
public class Lower2Upper {
	public static void main(String[] args) {
		Scanner Sc = new Scanner(System.in);
		String n1 = Sc.nextLine();
		String Lower = n1.toLowerCase();
		if(n1.equals(Lower)) {
			String High = n1.toUpperCase();
			System.out.print(High);
		}else {
			System.out.print(Lower);
		}
		
	}

}
