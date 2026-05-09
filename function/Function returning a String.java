import java.util.Scanner;

class FunctionReturningString {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int val = inp.nextInt();

        String binaryStr = convertToBinaryStr(val);
        System.out.println("Binary String: " + binaryStr);
        inp.close();
    }

    public static String convertToBinaryStr(int n) {
        String binary = "";
        if (n == 0) return "0";

        while (n > 0) {
            int bit = n % 2;
            binary = bit + binary;
            n = n / 2;
        }
        return binary;
    }
}
