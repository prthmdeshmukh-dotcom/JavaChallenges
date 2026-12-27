import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to sum of digits: ");
        System.out.print("Please enter the number: ");
        int num = input.nextInt();
        int sum = sumOfDigits(num);
        System.out.println("sum of Digits is: " + sum);
    }

    public static int sumOfDigits(int num) {
        int sum = 0;
        while (num >0){
            sum += num % 10;
            num /= 10;
        }
        return sum;


    }


}
