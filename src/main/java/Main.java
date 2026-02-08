import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        while(true){
            System.out.println();
            System.out.println("===== STUDENT UTILITY APP =====");
            System.out.println("1. Add two numbers\n" +
                    "2. Check if a number is EVEN or ODD\n" +
                    "3. Print numbers from 1 to N\n" +
                    "4. Display day of the week\n" +
                    "5. Exit\n" +
                    "Enter your choice:");

            int input = scan.nextInt();

            if(input == 1){
                System.out.println("Give first number: ");
                int first = scan.nextInt();
                System.out.println("Give second number: ");
                int second = scan.nextInt();

                addTwoNumbers(first, second);

            }else if(input == 2){
                System.out.println("Give the number to be checked: ");
                int num = scan.nextInt();

            } else if(input == 3){
                System.out.println("Give a number to print to: ");
                int num = scan.nextInt();

            }else if(input == 4){
                System.out.println("Give a number from 1-7: ");
                int num = scan.nextInt();

            }else if(input == 5){
                System.out.println("Thank you for using the app");
                break;
            }

        }

        scan.close();
    }

    public static void addTwoNumbers(int first, int second){
        int sum = first + second;
        System.out.println("Sum of " + first + " + " + second + " is: " + sum);
    }
}
