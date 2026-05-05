package workshop;

import java.io.*;

public class q8 {

    public static void main(String[] args) {

        String inputFile = "average_sales.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {

            String header = br.readLine();

            if (header == null) return;

            String[] headers = header.split(",");

            String outputFileName = headers[0] + ".txt";

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(outputFileName))) {

                String line;

                while ((line = br.readLine()) != null) {
                    bw.write(line);
                    bw.newLine();
                }
            }

            System.out.println("Data exported to " + outputFileName);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
