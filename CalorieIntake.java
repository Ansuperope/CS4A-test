// write your code below
import java.util.Scanner;

public class CalorieIntake {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your daily calorie intake in kcal:");
        double daily = input.nextInt();
        System.out.println("Today your calorie intake was " + daily + " kcal.");
    }
}