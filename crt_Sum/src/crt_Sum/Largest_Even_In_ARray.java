package crt_Sum;
import java.util.*;
public class Largest_Even_In_ARray {
	public static void main(String[] args) {
		Scanner Sc = new Scanner(System.in);
		int n = Sc.nextInt();
		int smallest= Integer.MAX_VALUE;
		int arr[] = new int[n];
		for(int i =0;i<n;i++) {
			arr[i]= Sc.nextInt();
			
		}
		for(int num:arr) {
			if(num%2==0) {
				if(num<smallest)
					smallest = num;
			}
		}
		if(smallest == Integer.MAX_VALUE) {
			System.out.print("No prime Numbers");
		}else {
		System.out.print(smallest);
		}
		
	}

}
