
import java.util.*;

class Student {
    String usn, name, branch;
    double cgpa;

    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    void display() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Branch: " + branch);
        System.out.println("CGPA: " + cgpa);
        System.out.println();
    }
}

public class college {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n--- College Placement System ---");
            System.out.println("1. Register Student");
            System.out.println("2. Search by USN");
            System.out.println("3. Remove Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine();

                    if (map.containsKey(usn)) {
                        System.out.println("Student already registered.");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();
                    sc.nextLine();

                    Student s = new Student(usn, name, branch, cgpa);
                    list.add(s);
                    map.put(usn, s);

                    System.out.println("Student registered successfully.");
                    break;

                case 2:
                    System.out.print("Enter USN: ");
                    usn = sc.nextLine();

                    if (map.containsKey(usn))
                        map.get(usn).display();
                    else
                        System.out.println("Student not found.");
                    break;

                case 3:
                    System.out.print("Enter USN: ");
                    usn = sc.nextLine();

                    Student st = map.remove(usn);

                    if (st != null) {
                        list.remove(st);
                        System.out.println("Student removed successfully.");
                    } else
                        System.out.println("Student not found.");
                    break;

                case 4:
                    if (list.isEmpty()) {
                        System.out.println("No students registered.");
                    } else {
                        Iterator<Student> it = list.iterator();

                        while (it.hasNext()) {
                            it.next().display();
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}
