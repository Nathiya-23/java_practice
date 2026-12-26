package array_number;

public class product_of_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        int arr[] = {10, 20, 30, 40, 50};

        int product = 0;
        double average;

        for(int i = 0; i < arr.length; i++) {

            product = product + arr[i];

        }

        average = (double) product / arr.length;

        System.out.println("product: " + product);
        System.out.println("Average: " + average);


	}

}
