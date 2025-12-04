package t8;

import java.util.Scanner;

public class Factorial {
    static int faktorial(int n){
        int h = 1;
        for(int i=1;i<=n;i++) h *= i;
        return h;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        System.out.println(faktorial(n));
    }
}
