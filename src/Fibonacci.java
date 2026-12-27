import java.util.Scanner;

class Fibonacci{
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("welcome to Fibonacci series:");
        System.out.print("Please enter the number upto which series has to be printed:");
        int num = input.nextInt();
        System.out.println("here is the fibonacci series:");
        printFibonacci(num);
    }
    public static void printFibonacci(int num){
        if(num < 0) return;
        System.out.print("0 ");
        if (num == 0) return;
        System.out.print("1 ");

        int first = 0, Second = 1;
        while(first + Second <= num){
            int third = first + Second;
            System.out.print(third + " ");
            first = Second;
            Second = third;
        }

    }
}
