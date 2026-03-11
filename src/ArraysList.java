import java.util.*;


public class ArraysList {
    public static void main(String[] args) {


        Random rand = new Random();
        Scanner sc = new Scanner(System.in);


        int size = 10;
        ArrayList<Integer> arr = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            arr.add(i, rand.nextInt(1, 11));
        }


        int choice;
        while (true) {
            System.out.println("""
                    [0] Exit
                    [1] Add new number
                    [2] Rewrite certain number
                    [3] Remove number
                    [4] Show array
                    [5] Sort array in two ways
                    
                    """);

            choice = sc.nextInt();
            switch (choice) {
                case 0:
                    exit();
                    break;

                case 1:
                    addNumber(arr, sc);
                    break;

                case 2:
                    setNumber(arr, sc);
                    break;

                case 3:
                    removeNumber(arr, sc);
                    break;

                case 4:
                    showArray(arr);
                    break;

                case 5:
                    sortArray(arr);
                    break;

                default:
                    System.out.println("Invalid option. Try again: \n");
            }
        }
    }

    static void exit() {
        System.out.println("Exiting...");
        System.exit(1);
    }

    static void addNumber(ArrayList<Integer> arr, Scanner sc) {

        System.out.println("Enter your number: ");
        int num = sc.nextInt();
        arr.add(num);
    }

    static void setNumber(ArrayList<Integer> arr, Scanner sc) {
        int setChoice = 0;
        System.out.println("Which number u want to rewrite? ");
        setChoice = sc.nextInt();

        int unum = 0;
        System.out.println("Enter your new number: ");
        unum = sc.nextInt();

        if (setChoice > arr.size())
            System.out.println("Invalid option. Try again: \n");
        else {
            arr.set(setChoice, unum);
        }
    }
    static void removeNumber(ArrayList<Integer> arr, Scanner sc) {
        System.out.println("Enter the index of number you want to remove: ");
        arr.remove(sc.nextInt());
    }

    static void showArray(ArrayList<Integer> arr) {
        System.out.printf("Array: %s\n", arr.toString());
    }
    static void sortArray(ArrayList<Integer> arr) {
        Collections.sort(arr);
        System.out.println("Positive sort: " + arr);
        Collections.reverse(arr);
        System.out.println("Negative sort: " + arr);
    }
}