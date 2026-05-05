package workshop;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class q6 {

    public static void main(String[] args) {

        String filePath = "products.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] parts = line.split(";");

                String product = parts[0];
                double price = Double.parseDouble(parts[1]);

                Product p = new Product(product, price);

                System.out.println("Product: " + p.name + ", Price: " + p.price);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}