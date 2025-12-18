import java.util.Scanner;

public class SimpleCalculator{

    public static void main(String[] args){
        System.out.println("Welcome to the simple calculator\n Please select your desired operation");
        System.out.println("1. Addition\n2. Subtraction\n3. Multiplication\n4. Division");
        Scanner input = new Scanner(System.in);
        int operation = input.nextInt();
        System.out.println("Please enter the first number: ");
        int firstNumber = input.nextInt();
        System.out.println("Please enter the second number: ");
        int secondNumber = input.nextInt();

        if (operation == 1){
            System.out.println("Anwser:" + add(firstNumber, secondNumber));

        }else if(operation == 2){
            System.out.println("Anwser:" + subtract(firstNumber, secondNumber));
        }else if(operation == 3){
            System.out.println("Anwser:" + multiply(firstNumber, secondNumber));
        }else if(operation == 4){
            System.out.println("Anwser:" + divide(firstNumber, secondNumber));
        }
        else{
            System.out.println("Invalid operation");
        }

    }

    public static int add(int a, int b){
        return a+b;
    }

    public static int subtract(int a, int b){
        return a-b;
    }

    public static int multiply(int a, int b){
        return a*b;
    }

    public static int divide(int a, int b){
        return a/b;
    }

}
