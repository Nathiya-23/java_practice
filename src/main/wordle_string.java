package main;
import java.util.*;

public class wordle_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		for(int i=0;i<t;i++) {
			String s=sc.next();
			String m=sc.next();
			StringBuilder n= new StringBuilder();
			char []arr1=s.toCharArray();
			char []arr2=m.toCharArray();
			for(int j=0;j<s.length();j++) {
				if (arr1[j]==arr2[j]) {
					n.append('G');
					
				}
				else {
					n.append('B');
				}
				
			}
			 System.out.println(n);
			
		}

	}

}
