package main;
import java.util.*;

public class automorphic_num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n= sc.nextInt();
		 int temp = n;

	     int square = n * n;
	     int count = 0;

	      while(temp != 0) {
	          count++;
	          temp = temp / 10;
	      }

	      int divisor = 1;

	      for(int i = 1; i <= count; i++) {
	          divisor = divisor * 10;
	      }

	       if(square % divisor == n) {
	           System.out.println("Automorphic Number");
	       }
	       else {
	           System.out.println("Not Automorphic Number");
	       }
	    }

	}


