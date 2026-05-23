package calculator;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double bubblegum = 202;
        double toffee = 118;
        double iceCream = 2250;
        double milkChocolate = 1680;
        double doughnut = 1075;
        double pancake = 80;

        System.out.println("Earned amount:");
        System.out.println(String.format(Locale.US, "Bubblegum: $%.0f", bubblegum));
        System.out.println(String.format(Locale.US, "Toffee: $%.0f", toffee));
        System.out.println(String.format(Locale.US, "Ice cream: $%.0f", iceCream));
        System.out.println(String.format(Locale.US, "Milk chocolate: $%.0f", milkChocolate));
        System.out.println(String.format(Locale.US, "Doughnut: $%.0f", doughnut));
        System.out.println(String.format(Locale.US, "Pancake: $%.0f", pancake));
        System.out.println();
        double income = bubblegum + toffee + iceCream + milkChocolate + doughnut + pancake;
        System.out.println(String.format(Locale.US, "Income: $%.1f", income));
        Scanner scanner = new Scanner(System.in);
        System.out.println("Staff expenses:");
        int staffExpenses = scanner.nextInt();
        System.out.println("Other expenses:");
        int otherExpenses = scanner.nextInt();
        System.out.println(String.format(Locale.US, "Net income: $%.1f", (income) - (staffExpenses + otherExpenses)));
    }
}