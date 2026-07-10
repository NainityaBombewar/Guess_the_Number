import java.util.Scanner;
import java.util.Random;

public class Main {
    static void main(String[] args) {
        Scanner in = new Scanner((System.in));
        String play="yes";

        while (play.equals("yes")){
            Random ran= new Random();
            int rand_no= ran.nextInt(100);
            int guess=-1;
            int tries=0;
            while (guess!=rand_no){
                System.out.print("Guess a number between 1 to 100: ");
                guess= in.nextInt();
                tries++;

                if (guess==rand_no){
                    System.out.println("Great! You guessed it right");
                    System.out.println("It only took you" + " "+ tries + " " +"guesses!");
                    System.out.println("Would you like to play again?");
                    System.out.print("Yes or No: ");
                    play=in.next().toLowerCase();
                    
                }
                else if (guess>rand_no) {
                    System.out.println("Your guess is too high. Try again");
                }
                else {
                    System.out.println("Your guess is too low. Try again");
                }
            }


        }
        in.close();
    }
}
