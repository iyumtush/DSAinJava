
package BasicArray;

import java.util.Scanner;

public class FindLargestNum {

    public static void FindLargestNum(int[] arr) {

        int largest = arr[0];

        for(int i = 1; i < arr.length; i++) {

            if(largest < arr[i]) {
                largest = arr[i];
            }
        }

        System.out.println(largest);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of array:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        FindLargestNum(arr);
    }
}
