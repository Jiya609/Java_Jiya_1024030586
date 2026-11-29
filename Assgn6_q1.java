import java.io.*;
import java.util.Scanner;

public class StudentFileHandling {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Write student details to a text file
        try (FileWriter fw = new FileWriter("students.txt")) {

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter roll number: ");
            String roll = sc.nextLine();

            System.out.print("Enter course: ");
            String course = sc.nextLine();

            fw.write("Name: " + name + "\n");
            fw.write("Roll Number: " + roll + "\n");
            fw.write("Course: " + course + "\n");

            System.out.println("Student record saved successfully.");

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }

        // Read student details from text file
        try (FileReader fr = new FileReader("students.txt")) {

            int ch;
            System.out.println("\nStudent Record:");

            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        // Copy a binary file using byte streams
        try (FileInputStream fis =
                    new FileInputStream("source.dat");
             FileOutputStream fos =
                    new FileOutputStream("copy.dat")) {

            int data;

            while ((data = fis.read()) != -1) {
                fos.write(data);
            }

            System.out.println("\nBinary file copied successfully.");

        } catch (IOException e) {
            System.out.println("Binary copy error: " + e.getMessage());
        }

        sc.close();
    }
}
