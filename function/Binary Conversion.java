import java.util.Scanner;

class BinaryConversion {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter Integer Number: ");
        int num = inp.nextInt();
        
        String res = "";
        int temp = num;
        while (temp > 0) {
            int rem = temp % 2;
            res = rem + res; 
            temp = temp / 2;
        }

        System.out.println("Binary Result: " + res);
        inp.close();
    }
}