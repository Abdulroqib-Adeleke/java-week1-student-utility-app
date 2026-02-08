import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Main use = new Main();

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

                use.addTwoNumbers(first, second);

            }else if(input == 2){
                System.out.println("Give the number to be checked: ");
                int num = scan.nextInt();

                use.evenOrOdd(num);

            } else if(input == 3){
                System.out.println("Give a number to print to: ");
                int num = scan.nextInt();

                use.printTo(num);

            }else if(input == 4){
                System.out.println("Give a number from 1-7: ");
                int num = scan.nextInt();

                use.dayOfWeek(num);

            }else if(input == 5){
                System.out.println("Thank you for using the app");
                break;
            }

        }

        scan.close();
    }

    public void addTwoNumbers(int first, int second){
        int sum = first + second;
        System.out.println("Sum of " + first + " + " + second + " is: " + sum);
    }

    public void evenOrOdd(int num){
        if(num % 2 == 0)
            System.out.println(num + " is an Even number");
        else
            System.out.println(num + " is an Odd number");
    }

    public void printTo(int num){
        for(int i = 1; i <= num; i++)
            System.out.println(i);
    }

    public void dayOfWeek(int num){
        switch (num){

            case 1:
                System.out.println("MONDAY");
                break;
            case 2:
                System.out.println("TUESDAY");
                break;
            case 3:
                System.out.println("WEDNESDAY");
                break;
            case 4:
                System.out.println("THURSDAY");
                break;
            case 5:
                System.out.println("FRIDAY");
                break;
            case 6:
                System.out.println("SATURDAY");
                break;
            case 7:
                System.out.println("SUNDAY");
                break;
            default:
                System.out.println("Invalid day");
        }

    }
}
