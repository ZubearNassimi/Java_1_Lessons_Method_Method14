package Lessons.Method.Method14;

import javax.swing.*;

public class Method14Test
{
    public static void main(String[ ] args)
    {
        double num1 = Double.parseDouble(JOptionPane.showInputDialog("Enter first number"));
        double num2 = Double.parseDouble(JOptionPane.showInputDialog("Enter second number"));
        double num3 = Double.parseDouble(JOptionPane.showInputDialog("Enter third number"));

        double result = Method14.max(num1, num2, num3);

        System.out.println("Maximum of " + num1 + ", " + num2 + " and " +num3 + " is "  + result);
        System.out.println("Maximum of 's' and 'n' is "+ Method14.max('s', 'n'));
    }
}