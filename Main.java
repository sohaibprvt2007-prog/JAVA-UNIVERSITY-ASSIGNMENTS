import java.util.Scanner;
public class Main {
    public static String[] hammingCodes(String[] array) {
        int N = array.length;
        if (N >= 1) array[0] = "h1";
        if (N >= 2) array[1] = "h2";
        int hNum = 3;
        int pos = 4;
        while (pos <= N) {
            array[pos - 1] = "h" + hNum;
            hNum++;
            pos = pos * 2;
        }
        return array;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Number Of Elements: ");
        int N = input.nextInt();
        String[] array = new String[N];
        for (int i = 0; i < N; i++) {
            array[i] = "d";
        }
        array = hammingCodes(array);
        System.out.print("{");
        for (int i = 0; i < N; i++) {
            System.out.print("'" + array[i] + "'");
            if (i < N - 1) System.out.print(", ");
        }
        System.out.print("}");
        input.close();
    }
}