import java.util.*;
public class Product {
    public static int calculatePro (int a, int b){
        int pro=(a*b);
        return pro;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int pro = calculatePro(a, b);
        System.out.println(pro);
        sc.close();
        
    }
}