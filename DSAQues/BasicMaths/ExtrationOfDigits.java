package BasicMaths;

import java.util.Scanner;


import java.util.Scanner;

public class ExtrationOfDigits {

    public static void ExtractDigits(int Num) {

        while (Num > 0) {

            int lastDigit = Num % 10;
            System.out.println(lastDigit);

            Num = Num / 10;  
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int Num = sc.nextInt();

        ExtractDigits(Num);
    }
}

