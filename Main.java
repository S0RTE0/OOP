import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
    Bank myBank = new Bank();

    myBank.createAccount("Vovp", 18, 1000);
    myBank.createAccount("Adriap", 17, 1000);
    myBank.createAccount("Dimp", 17, 1000);
    myBank.createAccount("Shtush", 6, 1000);
    myBank.createAccount("Bobalchuk", 7, 1000);

    myBank.printAccount();

    Scanner sc = new Scanner(System.in);
    myBank.transferMoney(sc.nextLong(), sc.nextLong(), 500);
    myBank.printAccount();


    }
}