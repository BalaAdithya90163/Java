package crt_Sum;
import java.util.*;
public class Prime_in_the_Digits {
	public static void main(String[] args) {
		Scanner Sc = new Scanner(System.in);
		int n = Sc.nextInt();
		int digit=0,count=0;
		while(n>0) {
			 digit = n%10;
			 if(isprime(digit)) {
				 count++;
			
				 
			 }
			 n/=10;
		}
		System.out.println(count);
	}
	public static boolean isprime(int n) {
		if(n<2) return false;
		for(int i=2;i<n;i++) {
			if(n%i==0)
				return false;
		}
		return true;
	}
	

}
