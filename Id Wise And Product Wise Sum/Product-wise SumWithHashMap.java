import java.util.*;
import java.io.*;

class Productwise_SumWithHashMap{
    public static void main(String[] args) {
        File f1 = new File("SalesEVESession (1).txt");
        Scanner inp;
        String dl;
        HashMap<String, Double> hm = new HashMap<>();
        try {
            inp = new Scanner(f1);
            dl = inp.nextLine();
            while (inp.hasNextLine()) {
                dl = inp.nextLine();
                if (dl.trim().isEmpty()) continue;
                String[] parts = dl.split("\t");
                String prodName = parts[1];
                double amt = Double.parseDouble(parts[2]) * Double.parseDouble(parts[3]);

                if (hm.containsKey(prodName)) {
                    hm.put(prodName, hm.get(prodName) + amt);
                } else {
                    hm.put(prodName, amt);
                }
            }
            inp.close();
        } catch (Exception e) {
            System.out.println("Processing Error: " + e.getMessage());
        } finally {
            System.out.println("Product Name --- Total");
            for (Map.Entry<String, Double> me : hm.entrySet()) {
                System.out.println(me.getKey() + " --- " + me.getValue());
            }
        }
    }
}