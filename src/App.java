import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        System.out.println("Du ska gissa ett tal mellan 1 och 10, du har 3 försök!");
        Random slump_generator = new Random();
        int hemligt_tal  = slump_generator.nextInt(9)+1;
        int försök = 3;

        for (int i = 0; i < försök; i++) 
        {
            System.out.println("Gissa ett tal 1-10:");
            int gissning = input.nextInt();

            if (gissning == hemligt_tal) 
            {
                System.out.println("Rätt gissat!");
                break;
            } 
            else if (gissning < hemligt_tal) 
            {
                System.out.println("För lågt!");
            } 
            else 
            {
                System.out.println("För högt!");
            } 
          input.close();

    }
}
}