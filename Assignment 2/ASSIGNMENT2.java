import java.util.Scanner;

public class ASSIGNMENT2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter matrix dimension (n): ");
        int n = sc.nextInt();

        int[][] table = new int[n][n];

        System.out.println("Input matrix values:");
        for (int i = 0; i < n; i++) {
            System.out.print("Line " + (i + 1) + ": ");
            for (int j = 0; j < n; j++) {
                table[i][j] = sc.nextInt();
            }
        }

        System.out.println("\n[ Displaying Matrix ]");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(table[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\nHorizontal Sums:");
        for (int i = 0; i < n; i++) {
            int rowSum = 0;
            for (int j = 0; j < n; j++) {
                rowSum += table[i][j];
            }
            System.out.println(" Row " + (i + 1) + " Total = " + rowSum);
        }

        System.out.println("\nVertical Sums:");
        for (int j = 0; j < n; j++) {
            int colSum = 0;
            for (int i = 0; i < n; i++) {
                colSum += table[i][j];
            }
            System.out.println(" Col " + (j + 1) + " Total = " + colSum);
        }

        int dMain = 0;
        int dBack = 0;
        for (int k = 0; k < n; k++) {
            dMain += table[k][k];
            dBack += table[k][n - 1 - k];
        }

        System.out.println("\nMain Diagonal: " + dMain);
        System.out.println("Reverse Diagonal: " + dBack);

        sc.close();
    }
}
