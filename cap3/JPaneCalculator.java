package cap3;

import javax.swing.JOptionPane;

public class JPaneCalculator {
    public static void main(String[] args) {

        int number1;
        int number2;
        int sum;

        String number1String = JOptionPane.showInputDialog("Insert first number: ");
        number1 = Integer.parseInt(number1String);

        String number2String = JOptionPane.showInputDialog("Insert second number: ");
        number2 = Integer.parseInt(number2String);

        sum = number1 + number2;

        String sumString = String.format("The sum is: %s.",sum);

        JOptionPane.showMessageDialog(null,sumString);
    }    
}
