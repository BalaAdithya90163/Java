package crt_Sum;
import java.util.*;
public class Sum_Of_Even_Number_in_Array {
	public static void main(String[] args) {
		Scanner Sc = new Scanner(System.in);
		int n  = Sc.nextInt();
		int count=0;
		int a[] = new int[n];
		for(int i=0;i<n;i++) {
			a[i]=Sc.nextInt();
			if(a[i]%2==0) {
				count++;
				
			}
		}
		if(count==0) {
			System.out.print(false);
		}else {
			System.out.println(count);
		}
	}

}
