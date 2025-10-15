import java.util.Scanner;

public class Sumofnumers {
    public static void main(String[] args) {
        int count = 0;
        int sum = 0;

        Scanner input = new Scanner(System.in);
        System.out.println("Enter four integer: ");

        while (count < 4) {

           int number = input.nextInt();
           sum += number;
           count++;

        }

        System.out.println("The sum is " + sum);

    }

}
