import java.util.*;
public class SumAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr [] = new int [n];

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
        arr[i] = sc.nextInt();
        sum = sum+arr[i];
        }
        double average = (double)sum/n;
        System.out.println(sum);
        System.out.println(average);
        sc.close();
    }
}