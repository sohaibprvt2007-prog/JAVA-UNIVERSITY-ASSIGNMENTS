import java.util.*;
import java.io.*;

class IDwise_SumWithoutHashMap {
    public static void main(String[] args) {
        File f1 = new File("SalesEVESession (1).txt");
        ArrayList<String[]> records = new ArrayList<>();
        try {
            Scanner inp = new Scanner(f1);
            inp.nextLine();
            while (inp.hasNextLine()) {
                String l = inp.nextLine();
                if (!l.trim().isEmpty()) records.add(l.split("\t"));
            }
            records.sort((r1, r2) -> r1[0].compareTo(r2[0]));

            double sum = 0;
            for (int k = 0; k < records.size(); k++) {
                sum += Double.parseDouble(records.get(k)[2]) * Double.parseDouble(records.get(k)[3]);

                if (k == records.size() - 1 || !records.get(k)[0].equals(records.get(k+1)[0])) {
                    System.out.println("Item Code: " + records.get(k)[0] + " --- Sum: " + sum);
                    sum = 0;
                }
            }
            inp.close();
        } catch (Exception ex) {
            System.out.println("Error in processing ID.");
        }
    }
}