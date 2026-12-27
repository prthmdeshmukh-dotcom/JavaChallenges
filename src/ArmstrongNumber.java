import java.util.Scanner;

public class ArmstrongNumber {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Welcome to Armsteong number : ");
        System.out.print("Please enter a number ");
        int num = input.nextInt();
        boolean isArmstrong = isArmstrong(num);
        System.out.println(isArmstrong);
        if (isArmstrong) {
            System.out.println("Your number is Armstrong number");
        } else {
            System.out.println("Your number is not Armstrong number");
        }
    }

    public static boolean isArmstrong(int num) {
        int noOfdigits = noOfDigits(num);
        int numCopy = num;
        System.out.println("no of digits: " + noOfdigits);
        int finalnumber = 0;
        while (num > 0) {
            int lastDigit = num % 10;
            num /= 10;
            finalnumber+= pow(lastDigit, noOfdigits);
        }
        System.out.println("final number is :" + finalnumber);
        return finalnumber== num;
    }

    public static int pow(int num1, int num2) {
        int result = 1;
        int i = 0;
        while (i < num2) {
            result *= num1;
            i++;
        }

        return result;
    }


    public static int noOfDigits(int numb) {
        int Digits = 0;
        while (numb > 0) {
            Digits = numb % 10;
        }
        return Digits;
    }
}