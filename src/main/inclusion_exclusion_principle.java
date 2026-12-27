package main;
import java.util.*;

public class inclusion_exclusion_principle {
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int k = sc.nextInt();

            int[] p = new int[k];

            for (int i = 0; i < k; i++) {
                p[i] = sc.nextInt();
            }

            int count = 0;

            for (int i = 1; i <= n; i++) {

                for (int j = 0; j < k; j++) {

                    if (i % p[j] == 0) {
                        count++;
                        break;
                    }
                }
            }

            System.out.println(count);
        }

        sc.close();
     }
}

