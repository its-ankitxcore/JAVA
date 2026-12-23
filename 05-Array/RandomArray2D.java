public class RandomArray2D {
    public static void main(String[] args) {
        int[][] nums = new int[3][4];

        for (int i = 0; i < nums.length; i++) {          // rows
            for (int j = 0; j < nums[i].length; j++) {   // columns
                nums[i][j] = (int) (Math.random() * 10);
                System.out.print(nums[i][j] + " ");
            }
            System.out.println();
        }
    }
}