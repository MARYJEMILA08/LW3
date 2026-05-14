package Q2;

import java.util.Scanner;

public class Q2 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first number");
        int Num1 = scanner.nextInt();
        System.out.println("Enter the Second number");
        int Num2 = scanner.nextInt();
        System.out.println("Enter the third number");
        int Num3 = scanner.nextInt();
        int smallest = Num1;
        if(Num1 > Num2){
            smallest = Num2;
        }else if(Num2>Num3){
            smallest = Num3;
        }
        System.out.println("The smallest Number is :" + smallest);
    }
}
