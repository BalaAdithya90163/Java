package crt_Sum;
import java.util.*;
public class Prime_palindrome {
	public static void main(String[] args) {
		Scanner Sc = new Scanner(System.in);
		int n = Sc.nextInt();
		if(isprime(n)&&isPalindrome(n)) {
			System.out.println("It is an Prime And Palindrome");
		}else {
			System.out.println("It was not an Prime/Palindrome");
		}
	}
	public static boolean isprime(int n) {
		if(n<2) return false;
		for(int i=2;i<n;i++) {
			if(n%i==0)
				return false;
		}
		return true;
	}
	public static boolean isPalindrome(int n) {
		int digit=0,rev=0;
		int org = n;
		while(n>0) {
			digit=n%10;
			rev = rev*10+digit;
			n/=10;
		}
		return org==rev;
	}

}
