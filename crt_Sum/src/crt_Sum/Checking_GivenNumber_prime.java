package crt_Sum;
import java.util.*;
public class Checking_GivenNumber_prime {
	public static void main(String[] args) {
		Scanner Sc = new Scanner(System.in);
		int n =Sc.nextInt();
		if(isprime(n)) {
			System.out.print("It is A prime Number");
		}else {
			System.out.println("Its is Not a Prime Number");
		}
	}
	public static boolean isprime(int n) {
		if(n<2) return false;
		for(int i=2;i<n;i++) {
			if(n%i==0) {
				return false;
			}
			
		}
		return true;
	}

}
