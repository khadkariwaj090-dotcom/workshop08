package workshop;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

class Student {
    String firstName;
    String lastName;
    String address;
    String contactNumber;
    String semester;
}

public class q5{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student s = new Student();

        System.out.print("Enter First Name: ");
        s.firstName = sc.nextLine();

        System.out.print("Enter Last Name: ");
        s.lastName = sc.nextLine();

        System.out.print("Enter Address: ");
        s.address = sc.nextLine();

        System.out.print("Enter Contact Number: ");
        s.contactNumber = sc.nextLine();

        System.out.print("Enter Semester: ");
        s.semester = sc.nextLine();

        try (FileWriter fw = new FileWriter("students.csv", true)) {
            fw.write(s.firstName + "," + s.lastName + "," + s.address + "," + s.contactNumber + "," + s.semester + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Student data saved successfully!");
    }
}