
import java.util.Scanner;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array size:");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("No second largest");
            sc.close();
            return;
        }

        int[] arr = new int[n];
        System.out.println("Enter array elements:");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        Integer largest = null;
        Integer secondLargest = null;

        for (int x : arr) {
            if (largest == null || x > largest) {
                secondLargest = largest;
                largest = x;
            } else if (x < largest &&
                    (secondLargest == null || x > secondLargest)) {
                secondLargest = x;
            }
        }

        if (secondLargest == null) {
            System.out.println("No second largest");
        } else {
            System.out.println("Second largest distinct number: " + secondLargest);
        }

        sc.close();
    }
}

