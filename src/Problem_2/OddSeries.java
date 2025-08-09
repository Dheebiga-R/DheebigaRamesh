package Problem_2;

import java.util.Scanner;

public class OddSeries {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int n = input.nextInt();
        printSeries(n);
    }

    private static void printSeries(int n) {
        if(n<=0){
            System.out.println("Enter proper number");
            return;
        }

        int num = 1;
        while(n>=1){
            System.out.print(num + " ");
            num += 2;
            n--;
        }
    }
}
