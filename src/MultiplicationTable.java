import java.util.Scanner;

public class MultiplicationTable {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the multiplication world\n");
        System.out.print("Please enter the first number: ");
        int num = scanner.nextInt();
        printMultiplicationTable(num);

    }
    public static void printMultiplicationTable(int num ){
        int i = 1;
        while (i <= 10) {
            System.out.println(num + " x " + i + " = " + (num * i));
            i++;
        }
    }
}
