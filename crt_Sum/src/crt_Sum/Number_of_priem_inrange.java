package crt_Sum;
import java.util.*;
public class Number_of_priem_inrange {
	public static void main(String[] args) {
		Scanner Sc = new Scanner(System.in);
		int start= Sc.nextInt();
		int End = Sc.nextInt();
		int count=0;
		for(int i=start;i<End;i++) {
			if(isprime(i)) {
				count++;
			}
		}
		System.out.println(count);
	}
	
	public static boolean isprime(int n) {
		if(n<2) return false;
		for(int i =2;i<n;i++) {
			if(n%i==0) {
				return false;
			}
			
		}
		return true;
	}

}
