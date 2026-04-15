package cap3;

import java.util.Scanner;

public class HeartRatesTest {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        HeartRates myHeartRates = new HeartRates("John", "Cena", 4, 13, 1997);
        HeartRates myHeartRates2 = new HeartRates(null, null, 0, 0, 0);

        System.out.println("This is: ");
        HeartRatesTest.displayHeartRates(myHeartRates);

        System.out.printf("Change second parameters: %nName: %n");
        String cName = input.nextLine();
        myHeartRates2.setName(cName);
        System.out.printf("%nLast Name: %n");
        String cLastName = input.nextLine();
        myHeartRates2.setLastName(cLastName);
        System.out.printf("%nBirth Month: %n");
        int birthMonth = input.nextInt();
        myHeartRates2.setMonth(birthMonth);
        System.out.printf("%nBirth Day: %n");
        int birthDay = input.nextInt();
        myHeartRates2.setDay(birthDay);
        System.out.printf("%nBirth Year: %n");
        int birthYear = input.nextInt();
        myHeartRates2.setYear(birthYear);

        System.out.printf("%nOld one is: %n");
        HeartRatesTest.displayHeartRates(myHeartRates);
        System.out.printf("%nNew one is: %n");
        HeartRatesTest.displayHeartRates(myHeartRates2);
    }

    public static void displayHeartRates(HeartRates myHeartRates){
        System.out.printf("%s %s%n%d max Heart Rates%n%s%n%n", myHeartRates.getName(), myHeartRates.getLasName(),
        myHeartRates.maxHeartRatesMethod(), myHeartRates.idealHeartRatesMethod());
    }
}
