public class Main {
    public static void main(String[] args) {
        Parser parser = new Parser();

        Expression expression = parser.parse("357");

        System.out.println(expression.calculate());
    }
}