package crt_Sum;
import java.util.*;
public class Sum_of_Primes {
	public static void main(String[] args) {
		Scanner Sc = new Scanner (System.in);
		int n = Sc.nextInt();
		int smallest= Integer.MAX_VALUE;
		int arr[] = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = Sc.nextInt();
		}
		for(int num:arr) {
			if(isprime(num)) {
				if(num<smallest)
					smallest=num;
			}
		}
		
		System.out.println(smallest);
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
