package workshop;

import java.io.*;
import java.util.*;

class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class q7 {

    public static void main(String[] args) {

        String inputFile = "products.txt";
        String outputFile = "average_sales.csv";

        List<Product> products = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {

            String line = br.readLine();

            while ((line = br.readLine()) != null) {

                String[] parts = line.split(";");

                String name = parts[0].trim();
                double price = Double.parseDouble(parts[1].replace(",", "").trim());

                products.add(new Product(name, price));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        Map<String, Double> sum = new HashMap<>();
        Map<String, Integer> count = new HashMap<>();

        for (Product p : products) {
            sum.put(p.name, sum.getOrDefault(p.name, 0.0) + p.price);
            count.put(p.name, count.getOrDefault(p.name, 0) + 1);
        }

        try (FileWriter fw = new FileWriter(outputFile)) {

            fw.write("Product,AveragePrice\n");

            for (String name : sum.keySet()) {
                double avg = sum.get(name) / count.get(name);
                fw.write(name + "," + avg + "\n");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Average sales exported to CSV file.");
    }
}
