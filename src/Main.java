import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Main Menu ===");
            System.out.println("[1] - Fraction");
            System.out.println("[2] - Forms");
            System.out.println("[3] - Exit");
            System.out.print("Select option: ");

            int choice = scanner.nextInt();

            if (choice == 1) {
                runTask1(scanner);
            } else if (choice == 2) {
                runTask2(scanner);
            } else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }

    private static void runTask1(Scanner s) {
        System.out.println("\n--- Task 1: Fraction ---");

        System.out.print("Enter fraction 1 (numerator denominator): ");
        Fraction f1 = new Fraction(s.nextInt(), s.nextInt());

        System.out.print("Enter fraction 2 (numerator denominator): ");
        Fraction f2 = new Fraction(s.nextInt(), s.nextInt());

        System.out.print("Choose operation (+, -, *, /): ");
        String op = s.next();

        if (op.equals("+")) f1.addition(f2).print();
        else if (op.equals("-")) f1.subtraction(f2).print();
        else if (op.equals("*")) f1.multiplication(f2).print();
        else if (op.equals("/")) f1.division(f2).print();
        else System.out.println("Error: Invalid operation!");
    }

    private static void runTask2(Scanner scanner) {
        System.out.println("\n--- Task 2: Form Analytics ---");
        Form[] forms = new Form[7];

        forms[0] = new Form("Dima", 1995, "Reading", false, 3000);
        forms[1] = new Form("Adrian", 1988, "Cycling", true, 4500);
        forms[2] = new Form("Vova", 1992, "Gaming", false, 3200);
        forms[3] = new Form("Stus", 1985, "Reading", true, 6000);
        forms[4] = new Form("Sasha", 1999, "Painting", false, 2500);
        forms[5] = new Form("Stas", 1990, "Cycling", true, 4800);

        scanner.nextLine();

        System.out.println("Enter your data.");
        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Birth Year: ");
        int year = Integer.parseInt(scanner.nextLine());

        System.out.print("Hobby: ");
        String hobby = scanner.nextLine();

        System.out.print("Is married? (true/false): ");
        boolean isMarried = Boolean.parseBoolean(scanner.nextLine());

        System.out.print("Salary: ");
        double salary = Double.parseDouble(scanner.nextLine());

        forms[6] = new Form(name, year, hobby, isMarried, salary);

        System.out.println("\n--- Form Analytics Results ---");
        FormAnalytics analytics = new FormAnalytics(forms);

        analytics.printTotalForms();
        analytics.printCountByYear(1990);
        analytics.printAverageAge();
        analytics.printAverageSalary();
        analytics.printHighEarners();
        analytics.printTop3Hobbies();
        analytics.printMarriedCount();

        System.out.println();
        analytics.printSortedByName();

        System.out.println();
        analytics.printSortedByAge();
    }
}