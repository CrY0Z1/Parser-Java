import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nВведите выражение: ");

        String input = scanner.nextLine();

        Parser parser = new Parser();

        Expression expression = parser.parse(input);

        System.out.println(expression.calculate());
    }
}