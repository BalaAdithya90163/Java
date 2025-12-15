package crt_Sum;
import java.util.*;
public class Smallest_Odd_Number_int_The_Given {
	public static void main(String[] args) {
		Scanner Sc = new Scanner(System.in);
		int odd= Integer.MAX_VALUE;
		int n = Sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++) {
			a[i]=Sc.nextInt();
			if(a[i]%2!=0) {
			if(a[i]<odd)
				odd=a[i];
		}
		}
		System.out.print(odd);
	}

}
