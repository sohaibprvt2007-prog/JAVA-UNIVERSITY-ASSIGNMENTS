import java.util.Scanner;

public class ASSignment_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter row size: ");
        int r = input.nextInt();
        System.out.print("Enter col size: ");
        int c = input.nextInt();

        int[][] data = new int[r][c];
        
        System.out.println("Input the values:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                data[i][j] = input.nextInt();
            }
        }

        System.out.println("\n--- Row Totals ---");
        for (int i = 0; i < r; i++) {
            int total = 0;
            for (int j = 0; j < c; j++) {
                total += data[i][j];
            }
            System.out.println("Row " + (i + 1) + " adds up to: " + total);
        }

        System.out.println("\n--- Col Totals ---");
        for (int j = 0; j < c; j++) {
            int total = 0;
            for (int i = 0; i < r; i++) {
                total += data[i][j];
            }
            System.out.println("Column " + (j + 1) + " adds up to: " + total);
        }

        if (r == c) {
            int diag1 = 0, diag2 = 0;
            for (int i = 0; i < r; i++) {
                diag1 += data[i][i];
                diag2 += data[i][r - 1 - i];
            }
            System.out.println("\nSum of Left Diagonal: " + diag1);
            System.out.println("Sum of Right Diagonal: " + diag2);
        } else {
            System.out.println("\nMatrix is not square, skipping diagonals.");
        }

        input.close();
    }
}