import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Main use = new Main(); //creating object of Class Main

        Scanner scan = new Scanner(System.in); // initialising scanner for user input

        //while loop keeps repeating until it is false or exited using break keyword
        while(true){
            System.out.println(); //prints an empty line
            System.out.println("===== STUDENT UTILITY APP =====");

            //App menu
            System.out.println("1. Add two numbers\n" +
                    "2. Check if a number is EVEN or ODD\n" +
                    "3. Print numbers from 1 to N\n" +
                    "4. Display day of the week\n" +
                    "5. Exit\n" +
                    "Enter your choice:");

            int input = scan.nextInt(); //scanner receives users choice

            //Logic of the App
            if(input == 1){
                System.out.println("Give first number: ");
                int first = scan.nextInt();
                System.out.println("Give second number: ");
                int second = scan.nextInt();

                use.addTwoNumbers(first, second); //calls add two numbers method

            }else if(input == 2){
                System.out.println("Give the number to be checked: ");
                int num = scan.nextInt();

                use.evenOrOdd(num); //calls even or odd method

            } else if(input == 3){
                System.out.println("Give a number to print to: ");
                int num = scan.nextInt();

                use.printTo(num); //calls print to users choice method

            }else if(input == 4){
                System.out.println("Give a number from 1-7: ");
                int num = scan.nextInt();

                use.dayOfWeek(num); // calls day of the week method

            }else if(input == 5){
                System.out.println("Thank you for using the app");
                break; //exit's the while loop
            }

        }
        scan.close(); //closes the scanner
    }

    //Method for addition of two numbers
    public void addTwoNumbers(int first, int second){
        int sum = first + second;
        System.out.println("Sum of " + first + " + " + second + " is: " + sum);
    }

    //method for checking even or odd numbers
    public void evenOrOdd(int num){
        String result = (num % 2 == 0) ? "Even" : "Odd";
        System.out.println(num + " is an " + result + " number");
    }

    //method for printing from 1 to the users choice
    public void printTo(int num){
        for(int i = 1; i <= num; i++)
            System.out.println(i);
    }

    //method for checking the day of the week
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
