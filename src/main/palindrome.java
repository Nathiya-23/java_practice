package main;
import java.util.*;

public class palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n =sc.nextInt();
		int temp=n;
		int rev=0;
		while(n!=0) {
			int rem=n%10;
			rev=rev*10+rem;
			n=n/10;
			
			
		}
		if(temp==rev) {
			System.out.print("palindrome");
		}
		else {
			System.out.print("not palindrome");
		}
		

	}

}
