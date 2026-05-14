package Q4;

import java.util.Scanner;

public class Q4 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the year");
        int year = scanner.nextInt();

        if(year%4 == 0){
            if (year%100==0){
                if (year%400==0){
                    System.out.println("Its a leap Year");
                }else {
                    System.out.println("its no a leap year");
                }

            }else{
                System.out.println("It's a leap Year");
            }

        }else{
            System.out.println("It's not a leap Year");
        }
    }

}
