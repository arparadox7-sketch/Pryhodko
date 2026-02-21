import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String answer;

        do {

            System.out.print("Enter temperature in Celsius: ");
            double temperature = scanner.nextDouble();
            scanner.nextLine();

            if (temperature < 0) {
                System.out.println("Мороз");
            } else if (temperature <= 15) {
                System.out.println("Прохолодно");
            } else {
                System.out.println("Тепло");
            }

            System.out.println("Would you like to repeat the algorithm?");
            answer = scanner.nextLine();

        } while (answer.equalsIgnoreCase("yes"));
    }
}
