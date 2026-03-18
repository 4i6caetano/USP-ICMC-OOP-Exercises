
import java.util.Scanner; //importing the Scanner method

public class FactorialCalculator {

    // Recursive method to calculate factorial
    public static int factorialRecursive(int n) {
        if (n == 0) {
            return 1;
        }
        return n * factorialRecursive(n - 1);
    }

    // Iterative method to calculate factorial
    public static int factorialIterative(int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static int sumOfNumbers(int n) {
        int sum = 0;
        for(int i = 1; i<=n; i++){
            sum += i;
        }
        return sum; //simple function to return the sum of 1 to a n number
    }

    public static void main(String[] args) {
        int userInput = 0;
        Scanner scn = new Scanner(System.in);

        System.out.print("Enter the number that will be used for the factorial calculation: ");
        if(!scn.hasNextInt()){
            System.out.println("The program does not support different types than an integer.");
            return; //Verification of integer input
        }
        else{
            userInput = scn.nextInt();
        }

        if(userInput < 0){
            System.out.println("Just positive numbers are allowed"); //positive numbers verification
            return;
        }

        System.out.println("Factorial of " + userInput + " (Recursive): " + factorialRecursive(userInput));
        System.out.println("Factorial of " + userInput + " (Iterative): " + factorialIterative(userInput));
        System.out.println("Sum of numbers 1 to " + userInput + " is:" + sumOfNumbers((userInput)));
    }
}

/*
Modifications to Make:
Input from User: Modify the program to accept an integer input from the user instead of using a hard-coded value. Use Scanner for input.
Error Handling: Add error handling to ensure the program only accepts positive integers. Display an error message for invalid inputs.
Additional Functionality:
Add a function that calculates the sum of all integers from 1 to n (inclusive), where n is the input number. Implement this function iteratively.
Modify the main method to call this new function and display its result.
*/
