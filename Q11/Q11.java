package Q11;

import java.util.Random;
import java.util.Scanner;

public class Q11 {
    static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        Random  rand = new Random();

        int num = rand.nextInt(100)+1;
        int guess = 0;

        System.out.println("Enter the number of words you want to guess: ");

        while (guess != num){
            System.out.println("Enter your guess :");
            guess = Sc.nextInt();

            if(guess < num){
                System.out.println("Your guess is low!");
            }else if(guess > num){
                System.out.println("Your guess is high!");
            }else{
                System.out.println("Your guess is correct!");
            }
        }
    }
}
