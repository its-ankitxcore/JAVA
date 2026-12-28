import java.util.*;
public class Character {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String Character = sc.nextLine();
        //String firstName = "Ankit";
        //String lastName = " Faujdar";
        //String fullName = firstName + lastName;
        //System.out.println(fullName);
        //System.out.println(fullName.length());
        for(int i=0;i<Character.length();i++){
            System.out.println(Character.charAt(i));
        }
        sc.close();
    }
}