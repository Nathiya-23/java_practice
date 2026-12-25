package main;
import java.util.*;

public class amstrong_num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int temp=n;
		int sum=0;
		while(n!=0) {
			int rem=n%10;
			sum=sum+rem*rem*rem;
			n=n/10;
			
			
			
			
		}
		 if(temp == sum) {
	            System.out.println("Armstrong Number");
	        }
	        else {
	            System.out.println("Not Armstrong Number");
	        }
		

	}

}
