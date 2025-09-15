import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

class Student {
    int rollNo;
    String name;
    double marks;

    public Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return rollNo + " - " + name + " : " + marks;
    }
}

public class StudentReportGenerator {import java.io.*;
import java.util.*;
import java.util.stream.*;

class Student {
    int rollNo;
    String name;
    double marks;

    public Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return rollNo + " - " + name + " : " + marks;
    }
}

public class StudentReportGenerator {
    public static void main(String[] args) {
        String fileName = "students.csv";
        List<String> lines = new ArrayList<>();

        // Step 1: Read all lines from CSV into a List
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        // Step 2: Convert lines to Student objects using Streams
        List<Student> students = lines.stream()
                .map(row -> row.split(","))
                .map(data -> new Student(
                        Integer.parseInt(data[0].trim()),
                        data[1].trim(),
                        Double.parseDouble(data[2].trim())))
                .collect(Collectors.toList());

        // Step 3: Print student list
        System.out.println("---- Student List ----");
        students.forEach(System.out::println);

        // Step 4: Calculate average marks
        double average = students.stream()
                .mapToDouble(s -> s.marks)
                .average()
                .orElse(0.0);
        System.out.println("\nAverage Marks: " + average);

        // Step 5: Find topper
        Student topper = students.stream()
                .max(Comparator.comparingDouble(s -> s.marks))
                .orElse(null);

        if (topper != null) {
            System.out.println("Topper: " + topper.name + " (" + topper.marks + ")");
        }
    }
}

