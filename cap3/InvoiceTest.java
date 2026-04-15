package cap3;

import java.util.Scanner;

public class InvoiceTest {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Invoice myInvoice = new Invoice(null, null, 0, 0);

        System.out.printf("The product %s, wich is %s, amount is %d and the price for each is %.2f.%n", myInvoice.getNumber(), myInvoice.getDescription(), 
        myInvoice.getAmount(), myInvoice.getPrice());

        System.out.println("Edit product number: ");
        int numberInt = input.nextInt();
        String number = String.valueOf(numberInt);
        myInvoice.setNumber(number);

        System.out.println("Edit product description: ");
        input.nextLine();                                                       //por algum motivo precisa limpar o buffer aqui pro Scanner ler a proxima linha.
        String description = input.nextLine();
        myInvoice.setDescription(description);

        System.out.println("Edit product amount: ");
        int amount = input.nextInt();
        myInvoice.setAmount(amount);

        System.out.println("Edit product price: ");
        double price = input.nextDouble();
        myInvoice.setPrice(price);

        System.out.printf("The product %s, wich is %s, amount is %d and the price for each is %.2f.%n", myInvoice.getNumber(), myInvoice.getDescription(), 
        myInvoice.getAmount(), myInvoice.getPrice());

        System.out.printf("Your Invoice Amount is: %.2f.%n", myInvoice.getInvoiceAmount());
    }
}
