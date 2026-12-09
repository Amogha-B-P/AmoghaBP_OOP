
import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String USN;
    String Name;
    Integer Marks;
    Result resultStatus;

    Student(String USN, String Name, Integer Marks) {
        this.USN = USN;
        this.Name = Name;
        this.Marks = Marks;
        calculateResult();
    }

    void calculateResult() {
        int marks = Marks;

        if (marks == -1) {
            resultStatus = Result.ABSENT;
        } else if (marks >= 40) {
            resultStatus = Result.PASS;
        } else {
            resultStatus = Result.FAIL;
        }
    }

    void displayResult() {
        System.out.println("\nStudent Details");
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Marks: " + Marks);
        System.out.println("Result Status: " + resultStatus);
    }
}

public class OnlineExamination {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        Integer marksObject = marks;

        Student s = new Student(usn, name, marksObject);

        s.displayResult();

        sc.close();
    }
}
