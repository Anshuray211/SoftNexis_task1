import java.util.Scanner;

public class task1_program_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Even & Odd Checker
        int number = sc.nextInt();
        System.out.println("Enter the number for Checking:"+number);

        System.out.println(number % 2 == 0 ? "Even":"Odd");
    }
}
