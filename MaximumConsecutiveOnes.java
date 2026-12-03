import java.util.Scanner;

public class MaximumConsecutiveOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int count = 0;
        int max = 0;

        for (int i = 0; i < n; i++) {

            if (a[i] == 1) {
                count++;

                if (count > max) {
                    max = count;
                }
            }
            else {
                count = 0;
            }
        }

        System.out.println("Maximum Consecutive Ones = " + max);
    }
}