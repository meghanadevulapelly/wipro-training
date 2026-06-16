//biggest number of two numbers

import java.util.Scanner;

class BiggestNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a > b) {
            System.out.println(a + " is Biggest Number");
        } else if (b > a) {
            System.out.println(b + " is Biggest Number");
        } else {
            System.out.println("Both numbers are equal");
        }

        sc.close();
    }
}