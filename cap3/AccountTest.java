package cap3;

import java.util.Scanner;

public class AccountTest {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        Account myAccount = new Account("Mary Jane",50.0);
        Account myAccount2 = new Account("Peter Parker", -7.23);

        AccountTest.displayAccount(myAccount);
        AccountTest.displayAccount(myAccount2);

        System.out.printf("Enter deposit amount for %s: %n", myAccount.getName());
        Double depositAmount = input.nextDouble();
        System.out.printf("%nadding %.2f to %s balance%n", depositAmount, myAccount.getName());
        myAccount.deposit(depositAmount);
        System.out.println();

        AccountTest.displayAccount(myAccount);
        AccountTest.displayAccount(myAccount2);

        System.out.printf("Enter deposit amount for %s: %n", myAccount2.getName());
        depositAmount = input.nextDouble();
        System.out.printf("%nadding %.2f to %s balance%n", depositAmount, myAccount2.getName());
        myAccount2.deposit(depositAmount);
        System.out.println();
        
        AccountTest.displayAccount(myAccount);
        AccountTest.displayAccount(myAccount2);
        System.out.println();

        System.out.printf("Withdraw, %s?%n", myAccount.getName());
        Double withdrawAmount = input.nextDouble();
        myAccount.withdraw(withdrawAmount);
        System.out.println();
        AccountTest.displayAccount(myAccount);
        System.out.println();

        System.out.printf("Withdraw, %s?%n", myAccount2.getName());
        withdrawAmount = input.nextDouble();
        myAccount2.withdraw(withdrawAmount);
        System.out.println();
        AccountTest.displayAccount(myAccount2);
    }

    public static void displayAccount(Account myAccount){
        System.out.printf("%s balance: $%.2f %n", myAccount.getName(), myAccount.getBalance());
    }

}
