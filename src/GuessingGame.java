import java.util.Scanner;

public class GuessingGame {

    public static void main(String[] args) {
        System.out.println("Number Guessing Game:) Try guess the number from 1 to 10");
        int randonNumber = (int) (Math.random()*10);
        Scanner input = new Scanner(System.in);
        int guesses = 3;

        for(int i=0;i<guesses;i++){
            int guess = input.nextInt();
            if(guess==randonNumber){
                System.out.println("You Win!! The number was "+randonNumber);
                return;
            }else if(guess<randonNumber){
                System.out.println("Too low, try again");
            }else if(guess>randonNumber)
            {
                System.out.println("Too high, try again");
            }
        }

    }
}
