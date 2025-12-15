package crt_Sum;
import java.util.*;
public class checking_VowelOrNot {
	public static void main(String[] args) {
		Scanner Sc = new Scanner(System.in);
		String a = Sc.next();
		String Lower = a.toLowerCase();
		if(Lower.equals("a")||Lower.equals("e")||Lower.equals("i")||Lower.equals("o")||Lower.equals("u")) {
			System.out.println("It is an Vowel");
		}else {
			System.out.println("It is An Consonent");
		}
		
	}

}
