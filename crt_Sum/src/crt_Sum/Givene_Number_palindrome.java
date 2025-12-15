package crt_Sum;
import java.util.*;
public class Givene_Number_palindrome {
	public static void main(String[] args) {
		Scanner Sc = new Scanner(System.in);
		int n = Sc.nextInt();
		if(isPalindrome(n)) {
			System.out.print("Is palindrome");
		}else {
			System.out.print("Not an palindrome");
		}
	}
	public static boolean isPalindrome(int n) {
		int digit=0,rev=0;
		int org=n;
		while(n>0) {
			digit = n%10;
			rev = rev * 10+  digit ;
			n=n/10;
		}
		return org==rev;
		
	}

}
