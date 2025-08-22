package Assignment5;

import java.util.Scanner;

public class ex12 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap mot so nguyen duong lon hon 1: ");
        int N = scanner.nextInt();

        if (N <= 1) {
            System.out.println("N phai lon hon 1.");
        } else {
            if (x(N)) {
                System.out.println(N + " la so nguyen to !");
            } else {
                System.out.println(N + " không la so nguyen to !");
            }
        }

    }

    public static boolean x(int n) {
        if (n == 2) {
            return true;
        }
        if (n <= 1 || n % 2 == 0) {
            return false;
        }

        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }
}
