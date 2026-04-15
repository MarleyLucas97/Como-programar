package cap3;
import java.util.Scanner;

public class HealthProfileTest {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        HealthProfile myHealthProfile = new HealthProfile(null, null, null, 0, 0, 0, 0, 0);

        HealthProfileTest.displayHealthProfile(myHealthProfile);

        System.out.println("Name: ");
        String nName = input.nextLine();
        myHealthProfile.setName(nName);
        System.out.println();
        
        System.out.println("Last Name: ");
        String lLastName = input.nextLine();
        myHealthProfile.setLastName(lLastName);
        System.out.println();

        System.out.println("Sex: ");
        String sSex = input.nextLine();
        myHealthProfile.setSex(sSex);
        System.out.println();

        System.out.println("Birth Month: ");
        int mMonth = input.nextInt();
        myHealthProfile.setMonth(mMonth);
        System.out.println();

        System.out.println("Birth Day: ");
        int dDay = input.nextInt();
        myHealthProfile.setDay(dDay);
        System.out.println();

        System.out.println("Birth Year: ");
        int yYear = input.nextInt();
        myHealthProfile.setYear(yYear);
        System.out.println();

        System.out.println("Height: ");
        double hHeight = input.nextDouble();
        myHealthProfile.setHeight(hHeight);
        System.out.println();

        System.out.println("Weight: ");
        double wWeight = input.nextDouble();
        myHealthProfile.setWeight(wWeight);
        System.out.println();

        HealthProfileTest.displayHealthProfile(myHealthProfile);
        HealthProfileTest.displayCardio(myHealthProfile);
        HealthProfileTest.displayIMC(myHealthProfile);
    }

    public static void displayHealthProfile(HealthProfile myHealthProfile){
        System.out.printf("%nProfile: %n%s %s%n%s%nAge: %n%d / %d / %d%n%d years%n%nHeight: %n%.2f%nWeight: %n%.2f%n", 
        myHealthProfile.getName(), myHealthProfile.getLastName(), myHealthProfile.getSex(), myHealthProfile.getMonth(), 
        myHealthProfile.getDay(), myHealthProfile.getYear(), myHealthProfile.ageMethod(), myHealthProfile.getHeight(), 
        myHealthProfile.getWeight());
    
    }

    public static void displayCardio(HealthProfile myHealthProfile){
        System.out.printf("%nMax cardiac frequency: %n%d%nIdeal frequency is between: %n%.2f and %.2f%n",
         myHealthProfile.maxHeartRatesMethod(), myHealthProfile.idealHeartRates1(), myHealthProfile.idealHeartRates2() );
    }

    public static void displayIMC(HealthProfile myHealthProfile){
        System.out.printf("%nBMI: %n%.2f%n", myHealthProfile.methodIMC());
        System.out.printf("%nBMI VALUES%nUnderweight: less than 18.5%nNormal: between 18.5 and 24.9%nOverweight: between 25 and 29.9%nObese: 30 or higher%n");
    }
}
