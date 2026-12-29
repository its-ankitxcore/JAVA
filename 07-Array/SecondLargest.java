import java.util.*;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        int second = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (arr[i] < max && arr[i] > second) {
                second = arr[i];
            }
        }

        System.out.println("max = " + max);
        System.out.println("second = " + second);

        sc.close();
    }
}