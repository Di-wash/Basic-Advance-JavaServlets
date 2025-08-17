package GroupPractice;

import java.util.Scanner;

public class NumberSumOfDigit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter any number: ");
        String number = scanner.next();
        int sum = 0;
        int temp = Integer.parseInt(number);

    for(int i = 0; i < number.length(); i++){
        sum += number.charAt(i)-'0'; //to convert the string character and add to the sum we use (-'0') String into Integer.
    }
        System.out.println("Sum of digits of " + temp + " is: " + sum);
    }
}
