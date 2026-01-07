import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Patient> list = new ArrayList<>();
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n1. Add Doctor");
            System.out.println("2. Add Appointment");
            System.out.println("3. View All");
            System.out.println("4. Demonstrate Polymorphism");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();
            } else {
                System.out.println("Please enter a number!");
                sc.nextLine();
                continue;
            }

            if (choice == 1) {
                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Specialization: ");
                String spec = sc.nextLine();

                list.add(new Doctor(name, age, spec));
                System.out.println("Doctor added successfully");

            } else if (choice == 2) {
                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Date: ");
                String date = sc.nextLine();

                list.add(new Appointment(name, age, date));
                System.out.println("Appointment added successfully");

            } else if (choice == 3) {
                for (Patient p : list) {
                    System.out.println(p);

                    if (p instanceof Doctor) {
                        System.out.println("Type: Doctor");
                    } else if (p instanceof Appointment) {
                        System.out.println("Type: Appointment");
                    }
                }

            } else if (choice == 4) {
                for (Patient p : list) {
                    p.work(); // POLYMORPHISM
                }
            }
        }

        System.out.println("Program ended");
    }
}
