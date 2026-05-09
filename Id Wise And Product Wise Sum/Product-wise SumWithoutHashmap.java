import java.util.*;
import java.io.*;

class Productwise_SumWithoutHashMap {
    public static void main(String[] args) {
        File f1 = new File("SalesEVESession (1).txt");
        ArrayList<String[]> dataList = new ArrayList<>();
        try {
            Scanner inp = new Scanner(f1);
            inp.nextLine(); 
            while (inp.hasNextLine()) {
                String line = inp.nextLine();
                if (!line.trim().isEmpty()) {
                    dataList.add(line.split("\t"));
                }
            }
            dataList.sort((a, b) -> a[1].compareTo(b[1]));

            double total = 0;
            for (int i = 0; i < dataList.size(); i++) {
                total += Double.parseDouble(dataList.get(i)[2]) * Double.parseDouble(dataList.get(i)[3]);

                if (i == dataList.size() - 1 || !dataList.get(i)[1].equals(dataList.get(i+1)[1])) {
                    System.out.println(dataList.get(i)[1] + " --- " + total);
                    total = 0;
                }
            }
            inp.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}