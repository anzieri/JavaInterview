import java.util.Scanner;

public class StudentGrades {

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter the 3 exam scores to calculate the average and print grade.");
        System.out.println("First score: ");
        int fisrtScore = input.nextInt();

        System.out.println("Second score: ");
        int secondScore = input.nextInt();

        System.out.println("Third score: ");
        int thirdScore = input.nextInt();

        int average = (fisrtScore + secondScore + thirdScore) / 3;

        if(average >= 90){
            System.out.println("Average score: " + average + ", Grade: A");
        }else if(average >= 80 && average < 90){
            System.out.println("Average score: " + average + ", Grade: B");
        }else if(average >= 70  && average < 80){
            System.out.println("Average score: " + average + ", Grade: C");
        }else if(average >= 60 &&  average < 70){
            System.out.println("Average score: " + average + ", Grade: D");
        }else{
            System.out.println("Average score: " + average + ", Grade: F");
        }

    }
}
