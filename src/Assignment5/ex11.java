package Assignment5;

import java.util.Random;

public class ex11 {

    public static void main(String[] args) {
        Random rand = new Random();
        int x, y;
        int count = 0;

        do {
            x = rand.nextInt(6) + 1; 
            y = rand.nextInt(6) + 1; 
            count++;
            System.out.println("Lan " + count + ": " + x + " va " + y);
        } while (x != y);

        System.out.println("Ban da tung ra so doi sau " + count + " lan thu!");
    }
}
