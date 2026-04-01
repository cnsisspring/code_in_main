import java.util.*;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int first = random.nextInt(10);
        int second = random.nextInt(10);
        int number = first * 10 + second;

        int count = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }

        //System.out.println(number);
        System.out.println(count);
    }
}