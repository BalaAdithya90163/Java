package crt_Sum;
import java.util.*;
public class Largest_from_3 {
	public static void main(String[] arrgs) {
		Scanner Sc = new Scanner (System.in);
		int a = Sc.nextInt();
		int b = Sc.nextInt();
		int c = Sc.nextInt();
		if(a>b&&a>c) {
			System.out.println("Ais the largest in the given"+a);
		}else if(b>a&&b>c) {
			System.out.print("B is the largest in  the gievn"+b);
		}else {
			System.out.print("C is the ;argest In the given "+c);
		}
		
	}

}
