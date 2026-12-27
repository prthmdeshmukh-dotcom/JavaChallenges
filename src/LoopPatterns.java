import java.util.Scanner;

public class LoopPatterns {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("We are here to print patterns \n");
        System.out.print("Please enter the number of rows: ");
        int rows = input.nextInt();
        printReverseRightHalfPyramid(rows);
    }

    public static void printReverseRightHalfPyramid(int maxRows) {
        int rows = maxRows;
        while (rows > 0) {
            int i = 0;
            while (i < rows) {
                System.out.print("*");
                i++;
            }
            System.out.println();
            rows--;
        }
    }
    public static void printFirstPattern(int maxRows) {
        System.out.println("Where is right Half pyramid?: ");
        int rows = 0;
        while (rows < maxRows) {
            System.out.print("*");
            int i = 0;
            while (i < rows) {
                System.out.print("*");
                i++;
            }
            System.out.println();
            rows++;
        }
    }
}


