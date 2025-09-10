public class HollowPyramid {
    public static void main(String[] args) {
        int n = 5; // height of pyramid

        for (int i = 1; i <= n; i++) {
            // spaces before stars
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // stars and spaces inside
            for (int j = 1; j <= 2 * i - 1; j++) {
                if (j == 1 || j == 2 * i - 1 || i == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}