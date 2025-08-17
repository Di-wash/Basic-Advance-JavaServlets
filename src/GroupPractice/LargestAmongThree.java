package GroupPractice;

import java.util.Scanner;

public class LargestAmongThree {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int first, second, third;
        System.out.println("Enter three numbers: ");
        first = scanner.nextInt();
        second = scanner.nextInt();
        third = scanner.nextInt();

        if(first > second && first > third){
            System.out.println( first + " is the largest.");
        }
        else if(second > third){
            System.out.println(second +" is the largest.");
        }
        else{
            System.out.println(third +  " is the largest number.");
        }
    }
}
