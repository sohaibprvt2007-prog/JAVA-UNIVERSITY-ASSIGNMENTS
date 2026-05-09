import java.util.Scanner;

class FunctionReturningIntegerArray {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = inp.nextInt();

        int[] binData = getBinaryAsArray(n);

        System.out.print("Binary in Array: ");
        for (int i = 0; i < binData.length; i++) {
            System.out.print(binData[i]);
        }
        inp.close();
    }

    public static int[] getBinaryAsArray(int number) {
        int[] tempArr = new int[40];
        int count = 0;

        while (number > 0) {
            tempArr[count] = number % 2;
            number = number / 2;
            count++;
        }

        // Creating exact size array to return
        int[] finalArr = new int[count];
        for (int i = 0; i < count; i++) {
            finalArr[i] = tempArr[count - 1 - i];
        }
        return finalArr;
        
    }
}