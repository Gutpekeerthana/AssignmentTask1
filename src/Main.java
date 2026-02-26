
import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.print("Enter id: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            int[] marks = new int[5];
            System.out.println("Enter 5 subject marks:");

            for (int j = 0; j < 5; j++) {
                marks[j] = sc.nextInt();
            }

            // Exception handling for invalid marks
            try {
                Student s = new Student(id, name, marks);
                list.add(s);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                i--;   // repeat same student input
            }
        }

        Collections.sort(list);

        System.out.println("\nSorted Student Details:");
        for (Student s : list) {
            System.out.println(s);
        }

        // Save to file
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("students.txt"));

            for (Student s : list) {
                bw.write(s.toFileString());
                bw.newLine();
            }

            bw.close();
            System.out.println("\nData saved to file.");

        } catch (IOException e) {
            System.out.println("Error writing file.");
        }

        // Read from file
        System.out.println("\nReading from file:");

        try {
            BufferedReader br = new BufferedReader(new FileReader("students.txt"));

            String line;

            while ((line = br.readLine()) != null) {
                Student s = Student.fromFileString(line);
                System.out.println(s);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }
}