package GroupPractice;

import java.util.Scanner;

public class SumOfNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter any number: ");
        int number = scanner.nextInt();
        int sum = 0;
        int digit;
        int temp = number;

        while (number != 0) {
            digit = number % 10;  // take out the last digit of the given input number 123%10==> 3, 12%10==>2, 1%10==>1
            sum += digit;         // this will add it to sum (0+3), (3+2), (3+2+1)
            number /= 10;         // it will remove last digit (number = 123/10 ==> 12), 12/10==>1, 1/10==0 so loop stops here!!!
        }

        System.out.println("Sum of digits of " + temp + " is: " + sum);
    }
}
