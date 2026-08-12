// Simple number guessing game implemented in java!

import java.util.Random;
import java.util.Scanner;

public class Main {
    public void main(){

        System.out.println("Welcome to the guess the number game!\n In this game you will try and guess a number between 0 - 10, you win if you get right, loose if get wrong.\n YOU HAVE 3 TRIES So choose wisely!");

        Scanner scanner = new Scanner(System.in);

        Random random = new Random();

        int tries = 0;

        while (tries <= 2){

            int number = random.nextInt(11);

            System.out.println("enter your guess: ");
            int guess = scanner.nextInt();

            if(guess == number){
                System.out.println("CORRECT!");
                break;
            }

            else {
                tries++;
                System.out.println("WRONG! Correct number is " + number);


            }

        }


        scanner.close();
    }
}
