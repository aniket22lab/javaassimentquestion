import java.util.Scanner;
public class Sum_upto_N {
     public static void main(String[] args) {
          Scanner s = new Scanner(System.in);
          System.out.print("Enter the number upto which you want the sum = ");
          int n = s.nextInt();
          int sum = n*(n+1)/2;
          System.out.print("Sum upto " + n + " digits is = "+ sum);
     }
}
