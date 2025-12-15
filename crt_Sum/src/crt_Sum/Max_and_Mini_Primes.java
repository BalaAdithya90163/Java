package crt_Sum;
import java.util.*;
public class Max_and_Mini_Primes {
	public static void main(String[] args) {
		Scanner Sc = new Scanner(System.in);
		int max = -1;
		int min = Integer.MAX_VALUE;
		int n = Sc.nextInt();
		int arr[] = new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=Sc.nextInt();
		}
		for(int i =0;i<n;i++) {
			if(isprime(arr[i])) {
				if(arr[i]>max) {
					max = arr[i];
				}
					if(arr[i]<min) {
					min=arr[i];
					}
					
					
				
				
				}
			}
		int diff = max-min;
		System.out.println(diff);
		
		}
	public static boolean isprime(int n) {
		if(n<2) return false;
		for(int i =2;i<n;i++) {
			if(n%i==0) return false;
		}
		return true;
		
	}

}
