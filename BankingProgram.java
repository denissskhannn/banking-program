import java.util.Scanner;

public class BankingProgram {

        static Scanner scanner = new Scanner(System.in);
        
    public static void main(String[] args) {


        double balance = 250;
        int option;
        boolean isExit = false;

        do{
        System.out.println("******************");
        System.out.println("BANKING PROGRAM");
        System.out.println("******************");
        System.out.println("1.Show balance");
        System.out.println("2.Deposit");
        System.out.println("3.Withdraw");
        System.out.println("4.Exit");

        System.out.print("Enter your choice: ");
        option = scanner.nextInt();

        switch(option) {
            case 1 -> showBalance(balance);
            case 2 -> balance += addMoney();
            case 3 -> balance -= withdrawMoney(balance);
            case 4 -> isExit = true;
            default -> System.out.println("Invalid choice");
        }
        }while(!isExit);

        System.out.println("****************************");
        System.out.println("Thank you! Have a nice day!");
        System.out.println("****************************");

        scanner.close();

    }
    static void showBalance(double balance) {
        System.out.println("******************");
        System.out.printf("Your balance is $%,.2f\n", balance);
    }
    static double addMoney() {

        double amount;

        System.out.println("How much would you like to deposit?");
        System.out.print("Enter an amount: ");
        amount = scanner.nextDouble();

        if(amount < 0) {
            System.out.println("******************");
            System.out.println("You cannot deposit a negative amount");
            return 0;
        }
        else {
            return amount;
        }
    }
    static double withdrawMoney(double balance) {

        double amount;

        System.out.println("How much would you like to withdraw?");
        System.out.print("Enter an amount: ");
        amount = scanner.nextDouble();

        if(amount < 0) {
            System.out.println("******************");
            System.out.println("You cannot withdraw a negative amount");
            return 0;
        }
        else if(amount > balance) {
            System.out.println("******************");
            System.out.println("Not enough money to withdraw so much");
            return 0;
        }
        else {
            return amount;
        }
    }
}
