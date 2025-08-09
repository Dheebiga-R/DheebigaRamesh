package Problem_3;

import java.util.Scanner;

public class OddSeriesV2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int n = input.nextInt();
        printSeries(n);
    }

    private static void printSeries(int n) {
        if(n%2==0){
            n -= 1;
        }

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

