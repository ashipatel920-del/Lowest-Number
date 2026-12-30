import java.util.Scanner;
public class problemE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] A = new int[n];
        int min = Integer.MAX_VALUE;
        int position =0;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (x < min) {
                min = x;
                position = i + 1;
            }
        }
         System.out.println(min + " " + position);
    }
}
