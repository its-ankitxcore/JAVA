import java.util.*;
public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr []= new int [n];

        for(int i=0;i<arr.length;i++){
            arr[i]= sc.nextInt();
        }
        int x = sc.nextInt();
        for(int i=0;i<n;i++){
            if (arr[i]==x){
                System.out.println("x found at index" + " " +i);
                
            }
        }
        sc.close();
    }
}