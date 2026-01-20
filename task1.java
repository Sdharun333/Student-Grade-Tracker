import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class task1 {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = in.nextInt();
        in.nextLine(); // consume leftover newline

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student name: ");
            String name = in.nextLine();

            System.out.print("Enter marks: ");
            int marks = in.nextInt();
            in.nextLine(); // consume newline

            students.add(new Student(name, marks));
        }

        int total = 0;
        int highest = students.get(0).marks;
        int lowest = students.get(0).marks;

        for (Student s : students) {
            total += s.marks;

            if (s.marks > highest)
                highest = s.marks;

            if (s.marks < lowest)
                lowest = s.marks;
        }

        double average = (double) total / n;

        System.out.println("\n----- Student Grade Report -----");
        System.out.println("Name\t\tMarks");

        for (Student s : students) {
            System.out.println(s.name + "\t\t" + s.marks);
        }

        System.out.println("--------------------------------");
        System.out.println("Average Marks: " + average);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks : " + lowest);

        in.close();
    }
}
