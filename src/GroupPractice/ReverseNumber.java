package GroupPractice;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter any number: ");
        int number = scanner.nextInt();
        int sum = 0;
        int digit;
        int temp = number;
        int reverse=0;

        while(number!=0){
            digit = number%10; //remove the last digit (123) --> 3. 12&10-->2, 1%10 ==1
            reverse = reverse*10 + digit; //3,32 --> 3*10+2=32 --> 32*10+1 = 321
            number = number/10; //12 --> 1
        }

        System.out.println("Reversed Number: " + reverse);
    }
}
