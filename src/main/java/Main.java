import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Parser parser = new Parser();

        System.out.println("\nВведите выражение: ");

        String input = scanner.nextLine();

        Expression expression = parser.parse(input);
        System.out.println(expression.calculate());
    }
}