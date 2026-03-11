import java.util.*;


public class Dict {
    public static void main(String[] args) {
        HashMap<String, String> map = new HashMap<>();

        Scanner sc = new Scanner(System.in);

        int choice;
        while (true) {
            System.out.println("""
                    [0] Exit
                    [1] Add new word
                    [2] Translate word
                    [3] Show dictionary
                    [4] Remove word
                    
                    """);

            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 0:
                    exit();
                    break;

                case 1:
                    addWord(sc, map);
                    break;

                case 2:
                    translateWord(sc, map);
                    break;

                case 3:
                    showDict(sc, map);
                    break;

                case 4:
                    removeWord(sc, map);
                    break;

                default:
                    System.out.println("Invalid option. Try again: \n");
            }
        }
    }

    static void addWord(Scanner sc, HashMap<String, String> map) {
        System.out.print("Enter your word: ");
        String word = sc.nextLine();

        System.out.print("Enter the translation of your word: ");
        String translation = sc.nextLine();
        map.put(word, translation);
    }

    static void translateWord(Scanner sc, HashMap<String, String> map) {
        System.out.println("Which word do you want to translate? ");
        String word = sc.nextLine();
        map.get(word);
        System.out.println("Translate" + word);
    }

    static void showDict(Scanner sc, HashMap<String, String> map) {
        System.out.println(map);
    }

    static void removeWord(Scanner sc, HashMap<String, String> map) {
        System.out.println("Which word you want to delete?");
        String word = sc.nextLine();
        map.remove(word);
    }

    static void exit() {
        System.out.println("Exiting...");
        System.exit(1);
    }

}

