public class Greatest {
    public static void main(String[] args) {
        int x=5;
        int y=6;
        int z=10;
        if (x>y && x>z)
            System.out.println("x is greatest");
        else if (y>z && y>x)
            System.out.println("y is greatest");
        else
            System.out.println("z is greatest");
    }
}