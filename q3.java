package workshop;

import java.io.*;
import java.util.*;

public class q3 {

    public List<Integer> read(String filePath) {
        List<Integer> numbers = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();

            if (line != null) {
                String[] parts = line.split(" ");
                for (String part : parts) {
                    numbers.add(Integer.parseInt(part));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return numbers;
    }

    public List<Integer> getEven(List<Integer> numbers) {
        List<Integer> evenList = new ArrayList<>();

        for (int num : numbers) {
            if (num % 2 == 0) {
                evenList.add(num);
            }
        }

        return evenList;
    }

    public List<Integer> getOdd(List<Integer> numbers) {
        List<Integer> oddList = new ArrayList<>();

        for (int num : numbers) {
            if (num % 2 != 0) {
                oddList.add(num);
            }
        }

        return oddList;
    }

    public void write(List<Integer> numbers, String filePath) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (int num : numbers) {
                bw.write(num + " ");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        NumberProcessor np = new NumberProcessor();

        List<Integer> numbers = np.read("input.txt");
        List<Integer> evenNumbers = np.getEven(numbers);
        List<Integer> oddNumbers = np.getOdd(numbers);

        np.write(evenNumbers, "even.txt");
        np.write(oddNumbers, "odd.txt");

        System.out.println("Processing complete!");
    }
}
