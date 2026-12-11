
import java.util.*;

public class Busroute {
    public static void main(String[] args) {
        LinkedList<String> route = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int choice, pos;
        String stop;

        do {
            System.out.println("\n--- Bus Route Management ---");
            System.out.println("1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Position");
            System.out.println("4. Remove by Name");
            System.out.println("5. Remove by Position");
            System.out.println("6. Search Stop");
            System.out.println("7. Display Route");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter stop: ");
                    stop = sc.nextLine();
                    route.addFirst(stop);
                    System.out.println("Stop added successfully.");
                    break;

                case 2:
                    System.out.print("Enter stop: ");
                    stop = sc.nextLine();
                    route.addLast(stop);
                    System.out.println("Stop added successfully.");
                    break;

                case 3:
                    System.out.print("Enter stop: ");
                    stop = sc.nextLine();
                    System.out.print("Enter position (0-based): ");
                    pos = sc.nextInt();
                    if (pos >= 0 && pos <= route.size()) {
                        route.add(pos, stop);
                        System.out.println("Stop added successfully.");
                    } else
                        System.out.println("Invalid position.");
                    break;

                case 4:
                    System.out.print("Enter stop name: ");
                    stop = sc.nextLine();
                    if (route.remove(stop))
                        System.out.println("Stop removed successfully.");
                    else
                        System.out.println("Stop not found.");
                    break;

                case 5:
                    System.out.print("Enter position (0-based): ");
                    pos = sc.nextInt();
                    if (pos >= 0 && pos < route.size()) {
                        route.remove(pos);
                        System.out.println("Stop removed successfully.");
                    } else
                        System.out.println("Invalid position.");
                    break;

                case 6:
                    System.out.print("Enter stop name: ");
                    stop = sc.nextLine();
                    if (route.contains(stop))
                        System.out.println("Stop found at position: " + route.indexOf(stop));
                    else
                        System.out.println("Stop not found.");
                    break;

                case 7:
                    System.out.println("Bus Route: " + route);
                    break;

                case 8:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 8);

        sc.close();
    }
}
