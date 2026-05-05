package workshop;

import java.io.*;
import java.util.*;

public class q9 {

    public static void main(String[] args) {

        String filePath = "students.csv";

        List<String> headers = new ArrayList<>();
        Map<String, List<String>> dataMap = new LinkedHashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line = br.readLine();

            if (line != null) {
                String[] cols = line.split(",");

                for (String col : cols) {
                    col = col.trim();
                    headers.add(col);
                    dataMap.put(col, new ArrayList<>());
                }
            }

            while ((line = br.readLine()) != null) {

                String[] values = line.split(",");

                for (int i = 0; i < values.length; i++) {
                    String value = values[i].trim();
                    String key = headers.get(i);
                    dataMap.get(key).add(value);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        for (String header : headers) {

            String fileName = header + ".txt";

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {

                for (String value : dataMap.get(header)) {
                    bw.write(value);
                    bw.newLine();
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Files created successfully!");
    }
}