import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class SpeedAvg {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Select the language");
        System.out.println("1. English");
        System.out.println("2. Farsi");

        Locale locale= new Locale("en","US");
        int choice = sc.nextInt();
        switch (choice) {
            case 1 ->locale = new  Locale("en","US");
            case 2 ->locale = new  Locale("fa","IR");

        }
        ResourceBundle rb = ResourceBundle.getBundle("MessagesBundle", locale);
        System.out.println(rb.getString("distance"));
        double distance = sc.nextDouble();
        System.out.println(rb.getString("time"));
        double time = sc.nextDouble();
        System.out.println(rb.getString("result") + " " + speedAvg(distance, time));
    }
    public static double speedAvg(double distance, double time) {
        if (time == 0) {
            throw new IllegalArgumentException("Time cannot be zero");
        }
        return distance / time;
    }
}
