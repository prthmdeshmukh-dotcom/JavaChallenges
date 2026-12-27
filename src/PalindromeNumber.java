import java.util.Scanner;

import static java.lang.Integer.reverse;

public class PalindromeNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("welcome to Palindrome Number:");
        System.out.print("Please enter your number:");
        int num = input.nextInt();
        boolean isPalindrome =isPalindrome(num);
        if (isPalindrome) {
            System.out.println("Your number is a palindrome number");
        } else {
            System.out.println("your number is not a palindrome  number");

        }


    }

    public static boolean isPalindrome(int num) {
        int reverse = reverse(num);
        return num == reverse;
    }
    public static int reverse(int num) {
    int newNum = 0;
    while (num > 0){
        int digit = num % 10;
        newNum = newNum * 10 + digit;
        num = num / 10;
    }
    return newNum;


    }
}

