import java.util.Scanner;

class StudentResult {
    // Private attributes (Encapsulation)
    private String name;
    private String studentID;
    private String department;
    private double subject1;
    private double subject2;
    private double subject3;

    // Constructor
    public StudentResult(String name, String studentID, String department, double subject1, double subject2, double subject3) {
        this.name = name;
        this.studentID = studentID;
        this.department = department;
        this.subject1 = subject1;
        this.subject2 = subject2;
        this.subject3 = subject3;
    }

    // Display student details
    public void displayDetails() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Name       : " + name);
        System.out.println("Student ID : " + studentID);
        System.out.println("Department : " + department);
        System.out.println("Subject 1 Marks: " + subject1);
        System.out.println("Subject 2 Marks: " + subject2);
        System.out.println("Subject 3 Marks: " + subject3);
        System.out.println("-----------------------------");
    }

    // Calculate total marks
    public double calculateTotal() {
        return subject1 + subject2 + subject3;
    }

    // Calculate average
    public double calculateAverage() {
        return calculateTotal() / 3.0;
    }

    // Display Grade
    public void displayGrade() {
        double avg = calculateAverage();
        System.out.println("Average Marks: " + avg);

        if (avg >= 80) {
            System.out.println("Grade: A+");
        } else if (avg >= 70) {
            System.out.println("Grade: A");
        } else if (avg >= 60) {
            System.out.println("Grade: B");
        } else if (avg >= 50) {
            System.out.println("Grade: C");
        } else if (avg >= 40) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F (Fail)");
        }
        System.out.println("-----------------------------");
    }

    // Update Marks
    public void updateMarks(int subjectNumber, double newMarks) {
        if (newMarks < 0 || newMarks > 100) {
            System.out.println("Invalid Marks! Must be between 0 - 100.");
            return;
        }

        if (subjectNumber == 1) subject1 = newMarks;
        else if (subjectNumber == 2) subject2 = newMarks;
        else if (subjectNumber == 3) subject3 = newMarks;
        else System.out.println("Invalid subject selection!");

        System.out.println("Marks updated successfully!");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking inputs
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter marks for Subject 1: ");
        double s1 = sc.nextDouble();

        System.out.print("Enter marks for Subject 2: ");
        double s2 = sc.nextDouble();

        System.out.print("Enter marks for Subject 3: ");
        double s3 = sc.nextDouble();

        // Create object
        StudentResult student = new StudentResult(name, id, dept, s1, s2, s3);

        int choice = 0;

        // Menu Loop
        while (choice != 5) {
            System.out.println("\n--- Student Result Portal ---");
            System.out.println("1. View Student Details");
            System.out.println("2. Calculate Total Marks");
            System.out.println("3. Calculate Average and Grade");
            System.out.println("4. Update Marks");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                student.displayDetails();
            } 
            else if (choice == 2) {
                System.out.println("Total Marks: " + student.calculateTotal());
            } 
            else if (choice == 3) {
                student.displayGrade();
            } 
            else if (choice == 4) {
                System.out.print("Which subject do you want to update? (1/2/3): ");
                int subject = sc.nextInt();
                System.out.print("Enter new marks: ");
                double newMarks = sc.nextDouble();
                student.updateMarks(subject, newMarks);
            } 
            else if (choice == 5) {
                System.out.println("Exiting... Thank You!");
            } 
            else {
                System.out.println("Invalid Choice! Try Again.");
            }
        }

        sc.close();
    }
}
