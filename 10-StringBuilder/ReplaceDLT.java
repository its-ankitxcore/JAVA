public class ReplaceDLT {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("I love Python");
        sb.replace(7, 13, "Java");

        System.out.println(sb);
    }
}