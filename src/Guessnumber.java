import java.util.Scanner;

public class Guessnumber {

    public static void main(String[] args) {
        int [] list = {1, 23, 35, 46, 55, 60};

            Scanner input = new Scanner(System.in);
            System.out.println("Enter number: ");
            int number = input.nextInt();
            int count = 0;
            for (int i = 1; i <= 5; i++) {

                if (number == list[i]) {
                    System.out.println(number + " is a same number");
                    break;
                } else {
                    System.out.println(number + " is not a same number");
                    break;
                }
            }


    }
}
